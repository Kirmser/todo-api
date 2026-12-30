package com.bootcamp.todo_api.model;

public record Tarea(
        Long id,
        String texto,
        Boolean hecha
) { }
