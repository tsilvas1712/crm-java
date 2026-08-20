package br.com.ntsistemasweb.views;

import java.util.Map;

import br.com.ntsistemasweb.core.Views;

public class ClientesView extends Views {

    public String novo(Map<String, Object> data) {
        return render("clientes/formulario", data);
    }
}
