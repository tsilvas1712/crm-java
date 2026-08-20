package br.com.ntsistemasweb.core;

import java.io.StringWriter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.thymeleaf.templateresolver.FileTemplateResolver;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

public abstract class Views {

    private static final TemplateEngine templateEngine = createTemplateEngine();

    protected String render(String templateName) {
        return render(templateName, Collections.<String, Object>emptyMap());
    }

    protected String render(String templateName, Map<String, Object> data) {
        Map<String, Object> layoutData = new HashMap<String, Object>(data);
        layoutData.put("viewTemplate", templateName);
        layoutData.putIfAbsent("pageTitle", "JavaCRM");
        layoutData.putIfAbsent("activePath", "");
        layoutData.putIfAbsent("usuario", "Usuário");

        return process("layouts/main", layoutData);
    }

    protected String renderStandalone(String templateName, Map<String, Object> data) {
        return process(templateName, data);
    }

    private String process(String templateName, Map<String, Object> data) {
        Context context = new Context();
        data.forEach(context::setVariable);

        StringWriter writer = new StringWriter();
        templateEngine.process(templateName, context, writer);
        return writer.toString();
    }

    private static TemplateEngine createTemplateEngine() {
        boolean developmentMode = Boolean.getBoolean("dev");
        org.thymeleaf.templateresolver.ITemplateResolver resolver;

        if (developmentMode) {
            FileTemplateResolver fileResolver = new FileTemplateResolver();
            fileResolver.setPrefix("src/main/resources/templates/");
            fileResolver.setSuffix(".html");
            fileResolver.setCharacterEncoding("UTF-8");
            fileResolver.setCacheable(false);
            resolver = fileResolver;
        } else {
            ClassLoaderTemplateResolver classLoaderResolver = new ClassLoaderTemplateResolver();
            classLoaderResolver.setPrefix("templates/");
            classLoaderResolver.setSuffix(".html");
            classLoaderResolver.setCharacterEncoding("UTF-8");
            resolver = classLoaderResolver;
        }

        TemplateEngine engine = new TemplateEngine();
        engine.setTemplateResolver(resolver);
        return engine;
    }
}
