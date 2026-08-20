package br.com.ntsistemasweb.views;

import java.util.Map;

import br.com.ntsistemasweb.core.Views;

public class DashboardView extends Views {

    public String render(Map<String, Object> data) {
        return render("dashboard", data);
    }
}
