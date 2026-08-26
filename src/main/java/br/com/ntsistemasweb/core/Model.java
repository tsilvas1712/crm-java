package br.com.ntsistemasweb.core;

import java.time.LocalDateTime;

public abstract class Model<ID> {
    private ID id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ID getId() {
        return id;
    }

    public void assignId(ID id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
