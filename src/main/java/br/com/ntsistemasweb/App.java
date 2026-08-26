package br.com.ntsistemasweb;

import static spark.Spark.port;

import br.com.ntsistemasweb.core.database.Database;
import br.com.ntsistemasweb.routes.AppRoutes;

public class App {
    public static void main(String[] args) {
        Database.migrate();

        port(8080); // Define a porta do servidor do seu CRM

        new AppRoutes().register();
    }
}
