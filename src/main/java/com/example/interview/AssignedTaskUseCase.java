package com.example.interview;

import com.example.interview.executor.Executor;
import com.example.interview.task.Task;

public class AssignedTaskUseCase {

    public void assignTask(Task task, Executor executor) {
        if (!executor.isActive()) {
            throw new IllegalArgumentException("Executor must be active");
        }
        task.assignExecutor(executor.getId());
    }
}
