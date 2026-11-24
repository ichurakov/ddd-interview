package com.example.interview.task;

import com.example.interview.executor.ExecutorId;

import java.util.Objects;

public class Task {

    private final TaskId id;
    private Title title;
    private TaskStatus status;
    private ExecutorId executorId;

    public Task(TaskId id, Title title) {
        this.id = Objects.requireNonNull(id, "ID не может null");
        this.title = Objects.requireNonNull(title, "title не может null");
        this.status = TaskStatus.NEW;
    }

    public void changeTitle(Title newTitle) {
        this.title = Objects.requireNonNull(newTitle, "newTitle не может null");
    }

    public void complete() {
        if (status == TaskStatus.COMPLETED) {
            throw new IllegalArgumentException("Нельзя завершить завершенную задачу");
        }
        if (status != TaskStatus.ASSIGNED) {
            throw new IllegalArgumentException("Можно завершить задачу только, если она была назначена");
        }
        this.status = TaskStatus.COMPLETED;
    }

    public void assignExecutor(ExecutorId executorId) {
        this.executorId = Objects.requireNonNull(executorId, "executorId не может быть null");
    }
    // UUID - 32 байта

    // TaskId - 48 байт
    // ExecutorId - 48 байт
    // Title - 160 байт
    // TaskStatus - 40 байт
    // Task header - 12 байт

    // Итого = 312 байт


    // память 128 Мб. сколько задач мы сможем создать?  128 * 1024 * 1024 / 312 = 430 185
}
