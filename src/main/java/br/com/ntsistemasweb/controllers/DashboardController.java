package br.com.ntsistemasweb.controllers;

import java.util.HashMap;
import java.util.Map;

import br.com.ntsistemasweb.core.Controller;
import br.com.ntsistemasweb.views.DashboardView;
import spark.Request;
import spark.Response;

public class DashboardController extends Controller {

    private final DashboardView view;

    public DashboardController() {
        this.view = new DashboardView();
    }

    public String index(Request request, Response response) {
        Map<String, Object> data = new HashMap<String, Object>();
        data.put("usuario", "Desenvolvedor PHP");
        data.put("totalLeads", 142);
        data.put("leadsNovos", 15);
        data.put("pageTitle", "Dashboard");
        data.put("activePath", "/");

        return view.render(data);
    }
}
