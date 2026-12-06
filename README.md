# obsession-todo

A todo list built with [Obsession](https://github.com/danyazero/obsession). Add a task, mark it
done, delete it.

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

- `Tasks.java`: keeps the tasks in a `ReactiveList` in a `@State` field. It shows a row for each
  task with `each(...)`, an empty view with `empty(...)`, and the number of tasks with `count(...)`.
- `TaskRow.java`: one row. It gets a `Ref<Task>` and marks or removes its own task.
- `CreateTask.java`: the input for a new task. It keeps the text in its own `@State` field and
  gives the new task to `Tasks` through a callback.
- `StatusDot.java`, `Corners.java`, `ActionButton.java`: small components with styles that change
  with the state, on hover, and on hover of a parent.
- `Home.java`: the page. `Head.java` adds a web font to its `<head>`.
