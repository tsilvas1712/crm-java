package br.com.ntsistemasweb.models;

import java.util.UUID;

import br.com.ntsistemasweb.core.Model;
import br.com.ntsistemasweb.enums.TenantStatus;

public class Tenant extends Model<UUID> {
    private String name;
    private String document;
    private String contactEmail;
    private String contactPhone;
    private String contactName;
    private TenantStatus status;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public TenantStatus getStatus() {
        return status;
    }

    public void setStatus(TenantStatus status) {
        this.status = status;
    }

    public boolean isActive() {
        return TenantStatus.ACTIVE.equals(this.status);
    }
}
