package com.example.interview.executor;

import lombok.Getter;

import java.util.Objects;

public class Executor {
    @Getter
    private final ExecutorId id;
    private FullName fullName;
    private ExecutorStatus status;

    public Executor(ExecutorId id, FullName fullName) {
        this.id = Objects.requireNonNull(id, "id не может быть null");
        this.fullName = Objects.requireNonNull(fullName, "id не может быть null");
        this.status = ExecutorStatus.INACTIVE;
    }

    public void changeName(FullName newFullName) {
        this.fullName = Objects.requireNonNull(newFullName, "newFullName не может быть null");
    }

    public void activate() {
        if (this.status == ExecutorStatus.ACTIVE) {
            throw new IllegalArgumentException("Нельзя активировать активного пользователя");
        }
        this.status = ExecutorStatus.ACTIVE;
    }

    public void deactivate() {
        if (this.status == ExecutorStatus.INACTIVE) {
            throw new IllegalArgumentException("Нельзя деактивировать неактивного пользователя");
        }
        this.status = ExecutorStatus.INACTIVE;
    }

    public boolean isActive() {
        return this.status == ExecutorStatus.ACTIVE;
    }
}
