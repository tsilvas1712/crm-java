package br.com.ntsistemasweb;

import static spark.Spark.*;
import java.util.Map;

import br.com.ntsistemasweb.utils.Views;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        port(8080); // Define a porta do servidor do seu CRM

        // Rota da Dashboard Principal
        get("/", (request, response) -> {
            // Simulando dados que viriam do banco (Leads do CRM)
            Map<String, Object> dados = new java.util.HashMap<String, Object>();
            dados.put("usuario", "Desenvolvedor PHP");
            dados.put("totalLeads", 142);
            dados.put("leadsNovos", 15);
            dados.put("pageTitle", "Dashboard");
            dados.put("activePath", "/");
            return Views.render("dashboard", dados);
        });

        // Rota para exibir o formulário de novos clientes
        get("/clientes/novo", (request, response) -> {
            Map<String, Object> dados = new java.util.HashMap<String, Object>();
            dados.put("pageTitle", "Novo cliente");
            dados.put("activePath", "/clientes/novo");
            return Views.render("clientes/formulario", dados);
        });
    }
}
