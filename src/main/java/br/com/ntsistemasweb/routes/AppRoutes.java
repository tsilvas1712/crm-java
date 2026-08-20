package br.com.ntsistemasweb.routes;

import br.com.ntsistemasweb.controllers.ClientesController;
import br.com.ntsistemasweb.controllers.DashboardController;

import static spark.Spark.get;

public class AppRoutes {

    private final DashboardController dashboardController;
    private final ClientesController clientesController;

    public AppRoutes() {
        this.dashboardController = new DashboardController();
        this.clientesController = new ClientesController();
    }

    public void register() {
        get("/", dashboardController::index);
        get("/clientes/novo", clientesController::novo);
    }
}
