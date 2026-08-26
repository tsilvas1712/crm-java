package br.com.ntsistemasweb.views.backoffice;

import br.com.ntsistemasweb.core.Views;

import java.util.Map;

public class TenantView extends Views{

    public String render(Map<String, Object> data) {
        return render("backoffice/tenant", data);
    }

}
