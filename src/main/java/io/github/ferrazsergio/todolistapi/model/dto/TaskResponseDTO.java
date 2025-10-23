package io.github.ferrazsergio.todolistapi.model.dto;

import io.github.ferrazsergio.todolistapi.model.entities.Task;
import io.github.ferrazsergio.todolistapi.model.enums.Status;

import java.time.LocalDateTime;

public record TaskResponseDTO(
        Long id,
        String title,
        String description,
        Status status,
        LocalDateTime createdAt
) {
    public static TaskResponseDTO fromEntity(Task task) {
        return new TaskResponseDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt()
        );
    }
}
