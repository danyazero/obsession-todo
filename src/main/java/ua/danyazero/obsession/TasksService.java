package ua.danyazero.obsession;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TasksService {
    private final List<Task> tasks = new ArrayList<>(List.of(
            new Task(0, "Create awesome framework", true),
            new Task(1, "Get a job", false),
            new Task(2, "Apply to vacancy", true)
    ));
    private int nextId = 3;

    public synchronized List<Task> getTasks() {
        return List.copyOf(tasks);
    }

    public synchronized Task createTask(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Write a title first");
        }
        var task = new Task(nextId++, title, false);
        tasks.add(task);
        return task;
    }

    public synchronized void setDone(int id, boolean done) {
        var index = indexOf(id);
        tasks.set(index, new Task(id, tasks.get(index).title(), done));
    }

    public synchronized void removeTask(int id) {
        tasks.remove(indexOf(id));
    }

    private int indexOf(int id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).id() == id) {
                return i;
            }
        }
        throw new IllegalArgumentException("Task with id " + id + " not found");
    }
}
