package sn.isi.l3gl.core.service;

import org.springframework.stereotype.Service;
import sn.isi.l3gl.core.Task;
import sn.isi.l3gl.core.TaskStatus;
import sn.isi.l3gl.core.repository.TaskRepository;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    // 🔹 0.0.1
    public Task createTask(String title, String description) {
        Task task = new Task(title, description, TaskStatus.TODO);
        return repository.save(task);
    }

    // 🔹 0.1.0
    public List<Task> listTasks() {
        return repository.findAll();
    }

    // 🔹 0.2.0
    public Task updateStatus(Long id, TaskStatus newStatus) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task non trouvée avec id " + id));
        task.setStatus(newStatus);
        return repository.save(task);
    }

    // 🔹 0.3.0
    public long countCompletedTasks() {
        return repository.countByStatus(TaskStatus.DONE);
    }


}