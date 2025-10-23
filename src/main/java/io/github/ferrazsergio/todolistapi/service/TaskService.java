package io.github.ferrazsergio.todolistapi.service;

import io.github.ferrazsergio.todolistapi.model.dto.CreateTaskDTO;
import io.github.ferrazsergio.todolistapi.model.dto.TaskResponseDTO;
import io.github.ferrazsergio.todolistapi.model.entities.Task;
import io.github.ferrazsergio.todolistapi.repository.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<TaskResponseDTO> findAll() {
        return taskRepository.findAll()
                .stream()
                .map(TaskResponseDTO::fromEntity)
                .toList();
    }

    public TaskResponseDTO findById(long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tarefa não encontrada"));
        return TaskResponseDTO.fromEntity(task);
    }

    @Transactional
    public TaskResponseDTO save(CreateTaskDTO createTaskDTO) {
        Task task = createTaskDTO.toEntity();
        Task savedTask = taskRepository.save(task);
        return TaskResponseDTO.fromEntity(savedTask);
    }

    @Transactional
    public void deleteById(long id) {
        if (!taskRepository.existsById(id)) {
            throw new EntityNotFoundException("Tarefa não encontrada");
        }
        taskRepository.deleteById(id);
    }

    @Transactional
    public TaskResponseDTO update(Long id, CreateTaskDTO dto) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tarefa não encontrada"));

        existingTask.setTitle(dto.title());
        existingTask.setDescription(dto.description());
        existingTask.setStatus(dto.status());

        Task updatedTask = taskRepository.save(existingTask);
        return TaskResponseDTO.fromEntity(updatedTask);
    }
}
