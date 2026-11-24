package com.example.interview.task;

import java.util.Objects;

// это для String = 128 байт + header 12 байт + 4 байта для округления = 144 (кратно 8) байт
// для Title = string + header 12 байт + 4 байта для округления = 160 байт
public record Title(String value) {

    public Title(String value) {
        Objects.requireNonNull(value, "title не может быть null");
        if (!value.matches("^[А-Яа-яёЁ ]{0,128}$")) {
            throw new IllegalArgumentException("title может содержать только буквы кириллицы и пробелы");
        }
        this.value = value;
    }
}
