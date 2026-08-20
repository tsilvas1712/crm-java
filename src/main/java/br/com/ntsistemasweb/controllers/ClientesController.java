package br.com.ntsistemasweb.controllers;

import java.util.HashMap;
import java.util.Map;

import br.com.ntsistemasweb.core.Controller;
import br.com.ntsistemasweb.views.ClientesView;
import spark.Request;
import spark.Response;

public class ClientesController extends Controller {

    private final ClientesView view;

    public ClientesController() {
        this.view = new ClientesView();
    }

    public String novo(Request request, Response response) {
        Map<String, Object> data = new HashMap<String, Object>();
        data.put("pageTitle", "Novo cliente");
        data.put("activePath", "/clientes/novo");

        return view.novo(data);
    }
}
