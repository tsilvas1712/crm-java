package br.com.ntsistemasweb.routes;

import br.com.ntsistemasweb.controllers.ClientesController;
import br.com.ntsistemasweb.controllers.DashboardController;
import br.com.ntsistemasweb.controllers.backoffice.TenantController;
import br.com.ntsistemasweb.repositories.TenantRepository;
import br.com.ntsistemasweb.services.TenantService;

import static spark.Spark.get;

public class AppRoutes {

    private final DashboardController dashboardController;
    private final ClientesController clientesController;
    private final TenantController tenantController;

    public AppRoutes() {
        this.dashboardController = new DashboardController();
        this.tenantController = new TenantController(new TenantService(new TenantRepository()));
        this.clientesController = new ClientesController();
    }

    public void register() {
        get("/", dashboardController::index);
        get("/clientes/novo", clientesController::novo);
        get("/backoffice/tenant", tenantController::index);
    }


}
