package br.com.ntsistemasweb.repositories;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.com.ntsistemasweb.core.repository.Repository;
import br.com.ntsistemasweb.models.Cliente;

public class ClienteRepository extends Repository<Cliente, Long> {
    @Override
    protected String tableName() {
        return "clientes";
    }

    @Override
    protected String[] columns() {
        return new String[] { "id", "nome", "email", "telefone", "created_at", "updated_at" };
    }

    @Override
    protected void bindInsert(PreparedStatement statement, Cliente cliente) throws SQLException {
        statement.setString(1, cliente.getNome());
        statement.setString(2, cliente.getEmail());
        statement.setString(3, cliente.getTelefone());
    }

    @Override
    protected void bindUpdate(PreparedStatement statement, Cliente cliente) throws SQLException {
        statement.setString(1, cliente.getNome());
        statement.setString(2, cliente.getEmail());
        statement.setString(3, cliente.getTelefone());
    }

    @Override
    protected Cliente mapRow(ResultSet result) throws SQLException {
        Cliente cliente = new Cliente();
        cliente.assignId(result.getLong("id"));
        cliente.setNome(result.getString("nome"));
        cliente.setEmail(result.getString("email"));
        cliente.setTelefone(result.getString("telefone"));
        cliente.setCreatedAt(result.getTimestamp("created_at").toLocalDateTime());
        cliente.setUpdatedAt(result.getTimestamp("updated_at").toLocalDateTime());
        return cliente;
    }
}