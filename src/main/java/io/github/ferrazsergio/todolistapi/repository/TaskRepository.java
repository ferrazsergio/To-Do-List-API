package io.github.ferrazsergio.todolistapi.repository;

import io.github.ferrazsergio.todolistapi.model.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task,Long> {
}
