package com.example.interview.task;

// для TaskStatus = 12 байт для заголовка + 4 байта (для int) + 24 байт = 40 (кратно 8) байт
public enum TaskStatus {
    NEW,
    ASSIGNED,
    COMPLETED
}
