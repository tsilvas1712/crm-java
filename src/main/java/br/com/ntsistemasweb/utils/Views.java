package br.com.ntsistemasweb.utils;

import java.io.StringWriter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.thymeleaf.TemplateEngine;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import org.thymeleaf.context.Context;

public class Views {

    private static final TemplateEngine templateEngine;

    static {
        ClassLoaderTemplateResolver resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/"); // Busca em src/main/resources/templates/
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");

        templateEngine = new TemplateEngine();
        templateEngine.setTemplateResolver(resolver);
    }

    // Renderiza uma view usando o layout padrão da aplicação.
    public static String render(String templateName) {
        return render(templateName, Collections.<String, Object>emptyMap());
    }

    // Renderiza uma view usando o layout padrão e os dados informados.
    public static String render(String templateName, Map<String, Object> dados) {
        Map<String, Object> layoutData = new HashMap<String, Object>(dados);
        layoutData.put("viewTemplate", templateName);
        if (!layoutData.containsKey("pageTitle")) {
            layoutData.put("pageTitle", "JavaCRM");
        }
        if (!layoutData.containsKey("activePath")) {
            layoutData.put("activePath", "");
        }
        if (!layoutData.containsKey("usuario")) {
            layoutData.put("usuario", "Usuário");
        }

        return process("layouts/main", layoutData);
    }

    // Renderiza uma página completa sem o layout padrão (ex: login ou erro).
    public static String renderStandalone(String templateName, Map<String, Object> dados) {
        return process(templateName, dados);
    }

    private static String process(String templateName, Map<String, Object> dados) {
        Context context = new Context();
        dados.forEach(context::setVariable);

        StringWriter writer = new StringWriter();
        templateEngine.process(templateName, context, writer);
        return writer.toString();
    }

}
