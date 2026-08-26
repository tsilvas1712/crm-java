package br.com.ntsistemasweb.core.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import br.com.ntsistemasweb.core.Model;
import br.com.ntsistemasweb.core.database.Database;

public abstract class Repository<T extends Model<ID>, ID> {
    @FunctionalInterface
    protected interface ConnectionFunction<R> {
        R apply(Connection connection) throws SQLException;
    }

    @FunctionalInterface
    protected interface ConnectionConsumer {
        void accept(Connection connection) throws SQLException;
    }

    protected abstract String tableName();

    protected abstract String[] columns();

    protected abstract void bindInsert(PreparedStatement statement, T entity) throws SQLException;

    protected abstract void bindUpdate(PreparedStatement statement, T entity) throws SQLException;

    protected abstract T mapRow(ResultSet result) throws SQLException;

    public T save(T entity) {
        if (entity.getId() == null) {
            return insert(entity);
        }
        return update(entity);
    }

    public Optional<T> findById(ID id) {
        String sql = "SELECT " + String.join(", ", columns()) + " FROM " + tableName() + " WHERE id = ?";
        return withConnection(connection -> {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setObject(1, id);
                try (ResultSet result = statement.executeQuery()) {
                    return result.next() ? Optional.of(mapRow(result)) : Optional.empty();
                }
            }
        }, "Nao foi possivel buscar o registro");
    }

    public List<T> findAll() {
        String sql = "SELECT " + String.join(", ", columns()) + " FROM " + tableName() + " ORDER BY id";
        List<T> entities = new ArrayList<T>();

        return withConnection(connection -> {
            try (PreparedStatement statement = connection.prepareStatement(sql);
                    ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    entities.add(mapRow(result));
                }
                return entities;
            }
        }, "Nao foi possivel listar os registros");
    }

    public void deleteById(ID id) {
        String sql = "DELETE FROM " + tableName() + " WHERE id = ?";
        withConnection(connection -> {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setObject(1, id);
                statement.executeUpdate();
            }
        }, "Nao foi possivel remover o registro");
    }

    protected final <R> R withConnection(ConnectionFunction<R> function, String errorMessage) {
        try (Connection connection = Database.getConnection()) {
            return function.apply(connection);
        } catch (SQLException exception) {
            throw new IllegalStateException(errorMessage, exception);
        }
    }

    protected final void withConnection(ConnectionConsumer consumer, String errorMessage) {
        withConnection(connection -> {
            consumer.accept(connection);
            return null;
        }, errorMessage);
    }

    private T insert(T entity) {
        String columns = String.join(", ", columnsWithoutId());
        String placeholders = repeatPlaceholders(columnsWithoutId().length);
        String sql = "INSERT INTO " + tableName() + " (" + columns + ") VALUES (" + placeholders + ") RETURNING id, created_at, updated_at";

        return withConnection(connection -> {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                bindInsert(statement, entity);
                try (ResultSet result = statement.executeQuery()) {
                    if (result.next()) {
                        entity.assignId((ID) result.getObject("id"));
                        entity.setCreatedAt(result.getTimestamp("created_at").toLocalDateTime());
                        entity.setUpdatedAt(result.getTimestamp("updated_at").toLocalDateTime());
                        return entity;
                    }
                    throw new IllegalStateException("Registro nao foi persistido");
                }
            }
        }, "Nao foi possivel cadastrar o registro");
    }

    private T update(T entity) {
        String[] fields = columnsWithoutId();
        StringBuilder sqlBuilder = new StringBuilder("UPDATE ").append(tableName()).append(" SET ");
        for (int i = 0; i < fields.length; i++) {
            if (i > 0) {
                sqlBuilder.append(", ");
            }
            sqlBuilder.append(fields[i]).append(" = ?");
        }
        sqlBuilder.append(", updated_at = CURRENT_TIMESTAMP WHERE id = ?");

        String sql = sqlBuilder.toString();
        return withConnection(connection -> {
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                bindUpdate(statement, entity);
                statement.setObject(fields.length + 1, entity.getId());
                statement.executeUpdate();
                return findById(entity.getId()).orElseThrow(
                        () -> new IllegalStateException("Registro nao encontrado para atualizacao"));
            }
        }, "Nao foi possivel atualizar o registro");
    }

    private String[] columnsWithoutId() {
        String[] allColumns = columns();
        List<String> fields = new ArrayList<String>();
        for (String column : allColumns) {
            if (!"id".equalsIgnoreCase(column)) {
                fields.add(column);
            }
        }
        return fields.toArray(new String[0]);
    }

    private String repeatPlaceholders(int length) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < length; i++) {
            if (i > 0) {
                builder.append(", ");
            }
            builder.append("?");
        }
        return builder.toString();
    }
}