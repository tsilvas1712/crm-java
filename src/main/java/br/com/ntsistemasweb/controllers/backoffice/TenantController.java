package br.com.ntsistemasweb.controllers.backoffice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import br.com.ntsistemasweb.core.Controller;
import br.com.ntsistemasweb.models.Tenant;
import br.com.ntsistemasweb.services.TenantService;
import br.com.ntsistemasweb.views.backoffice.TenantView;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import spark.Request;
import spark.Response;

/**
 *
 * @author thiago
 */
public class TenantController extends Controller {

    private static final Logger log = LoggerFactory.getLogger(TenantController.class);
    private final TenantView view;
    private final TenantService service;

    public TenantController(TenantService service) {
        this.service = service;
        this.view = new TenantView();
    }

    public String index(Request request, Response response) {
        List<Tenant> tenants = service.findAll();
        log.info("Tenants encontrados: {}", tenants.size());
        Map<String, Object> data = new HashMap<String, Object>();
        data.put("usuario", "Desenvolvedor PHP");
        data.put("totalTenants", tenants.size());
        data.put("totalTenantsAtivos", tenants.stream().filter(Tenant::isActive).count());
        data.put("totalTenantsInativos", tenants.stream().filter(tenant -> !tenant.isActive()).count());
        data.put("pageTitle", "Tenant");
        data.put("activePath", "/backoffice/tenant");

        return view.render(data);
    }

}
