# obsession-todo

A todo list built with [Obsession](https://github.com/danyazero/obsession). Add a task, mark it
done, delete it. The changes are saved on the server.

![The todo list in the browser](docs/demo.gif)

## Run it

You need Java 21.

```bash
git clone https://github.com/danyazero/obsession-todo.git
cd obsession-todo
./gradlew bootRun
```

Open http://localhost:8080.

## What is inside

- `Home.java`: the page. Its `@Load` method gets tasks from `TasksService` and keeps
  them in a `ReactiveList` in a `@State` field. Its `@Head` method sets the tab title, with the
  number of tasks in it, and adds a web font.
- `TasksService.java`: a Spring `@Service` that keeps the tasks in memory. Loaders and server
  handlers take it as a parameter.
- `Tasks.java`: gets the list and a callback that adds a task from `Home`. It shows a row for
  each task with `each(...)`, an empty view with `empty(...)`, and the number of tasks and of done
  tasks.
- `TaskRow.java`: one row. It gets a `Ref<Task>`. Its server handlers mark and remove the task in
  the service, then change the row.
- `CreateTask.java`: the form for a new task. Its server handler creates the task in the service.
  The button is disabled while the call runs, and an error shows below the form when the call
  fails.
- `TextField.java`: an input with a `@Bound` field. When you type, it changes the draft of
  `CreateTask`.
- `StatusDot.java`, `Corners.java`, `ActionButton.java`: small components with styles that change
  with the state, on hover, and on hover of a parent.
