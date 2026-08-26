package br.com.ntsistemasweb.repositories;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.com.ntsistemasweb.core.repository.Repository;
import br.com.ntsistemasweb.enums.TenantStatus;
import br.com.ntsistemasweb.models.Tenant;

public class TenantRepository extends Repository<Tenant, java.util.UUID> {
    @Override
    protected String tableName() {
        return "tenants";
    }

    @Override
    protected String[] columns() {
        return new String[] {
            "id",
            "name",
            "document",
            "contact_email",
            "contact_phone",
            "contact_name",
            "status",
            "created_at",
            "updated_at"
        };
    }

    @Override
    protected void bindInsert(PreparedStatement statement, Tenant tenant) throws SQLException {
        statement.setString(1, tenant.getName());
        statement.setString(2, tenant.getDocument());
        statement.setString(3, tenant.getContactEmail());
        statement.setString(4, tenant.getContactPhone());
        statement.setString(5, tenant.getContactName());
        statement.setString(6, tenant.getStatus().name());
    }

    @Override
    protected void bindUpdate(PreparedStatement statement, Tenant tenant) throws SQLException {
        statement.setString(1, tenant.getName());
        statement.setString(2, tenant.getDocument());
        statement.setString(3, tenant.getContactEmail());
        statement.setString(4, tenant.getContactPhone());
        statement.setString(5, tenant.getContactName());
        statement.setString(6, tenant.getStatus().name());
    }

    @Override
    protected Tenant mapRow(ResultSet result) throws SQLException {
        Tenant tenant = new Tenant();
        tenant.assignId((java.util.UUID) result.getObject("id"));
        tenant.setName(result.getString("name"));
        tenant.setDocument(result.getString("document"));
        tenant.setContactEmail(result.getString("contact_email"));
        tenant.setContactPhone(result.getString("contact_phone"));
        tenant.setContactName(result.getString("contact_name"));
        tenant.setStatus(TenantStatus.valueOf(result.getString("status")));
        tenant.setCreatedAt(result.getTimestamp("created_at").toLocalDateTime());
        tenant.setUpdatedAt(result.getTimestamp("updated_at").toLocalDateTime());
        return tenant;
    }
}
