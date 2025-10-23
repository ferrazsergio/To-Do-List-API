package io.github.ferrazsergio.todolistapi.model.dto;

import io.github.ferrazsergio.todolistapi.model.entities.Task;
import io.github.ferrazsergio.todolistapi.model.enums.Status;
import jakarta.validation.constraints.NotNull;

public record CreateTaskDTO(
        @NotNull(message = "O titulo não pode ser nulo")
        String title,
        String description,
        @NotNull(message = "O status não pode ser nulo")
        Status status) {
    public Task toEntity() {
        return new Task(this.title,this.description,this.status);
    }
}
