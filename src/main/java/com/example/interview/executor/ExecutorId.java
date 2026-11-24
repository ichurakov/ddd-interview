package com.example.interview.executor;

import java.util.Objects;
import java.util.UUID;

public record ExecutorId(UUID value) {

    public ExecutorId(UUID value) {
        this.value = Objects.requireNonNull(value, "ExecutorId не может быть null");
    }
}
