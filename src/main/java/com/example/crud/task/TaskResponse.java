package com.example.crud.task;

public record TaskResponse(Long id, String title, String description, boolean done) {

    static TaskResponse from(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription(), task.isDone());
    }
}
