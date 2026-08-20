package br.com.ntsistemasweb;

import static spark.Spark.port;

import br.com.ntsistemasweb.routes.AppRoutes;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        port(8080); // Define a porta do servidor do seu CRM

        new AppRoutes().register();
    }
}
