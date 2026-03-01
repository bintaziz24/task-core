package sn.isi.l3gl.core.repository;

import sn.isi.l3gl.core.Task;
import sn.isi.l3gl.core.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {

    long countByStatus(TaskStatus status);

}