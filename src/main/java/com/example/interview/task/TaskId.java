package com.example.interview.task;

import java.util.Objects;
import java.util.UUID;

public record TaskId(UUID value) {

    public TaskId(UUID value) {
        this.value = Objects.requireNonNull(value, "id не может быть null");
    }
}
