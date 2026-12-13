package ua.danyazero.obsession;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TasksService {
    public List<Task> getTasks() {
        return List.of(
                new Task(0, "Create awesome framework", true),
                new Task(1, "Get a job", false),
                new Task(2, "Apply to vacancy", true)
        );
    }
}
