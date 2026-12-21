package ua.danyazero.obsession;

import ua.danyazero.obsession.api.Text;
import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.list.Ref;
import ua.danyazero.obsession.api.style.*;
import ua.danyazero.obsession.api.view.ReactiveView;

import static ua.danyazero.obsession.api.elements.ReactiveElements.div;
import static ua.danyazero.obsession.api.style.Css.*;

public class TaskRow implements ReactiveComponent {

    Ref<Task> task;

    public TaskRow(Ref<Task> task) {
        this.task = task;
    }

    void toggle(TasksService service) {
        var done = !task.get().isDone();
        task.set(Task::isDone, done);
        try {
            service.setDone(task.get().id(), done);
        } catch (Exception failure) {
            task.set(Task::isDone, !done);
        }
    }

    void removeTask(TasksService service) {
        service.removeTask(task.get().id());
        task.remove();
    }

    @Override
    public ReactiveView render() {
        return div(it -> it.style(TASK),
                new StatusDot(task.get().isDone(), this::toggle),
                div(it -> it.style(TITLE), Text.of(task.get().title())),
                div(it -> it.style(ACTIONS),
                        new ActionButton("del", this::removeTask)
                ),
                new Corners(10, -1, false)
        );
    }

    final Style TASK = s -> s
            .group(Corners.CARD)
            .boxSizing(BoxSizing.BORDER_BOX)
            .position(Position.RELATIVE)
            .display(Display.FLEX)
            .alignItems(AlignItems.CENTER)
            .gap(px(14))
            .padding(px(14), px(16))
            .border(px(1), BorderStyle.SOLID, rgba(165, 201, 202, 0.18))
            .hover(st -> st.borderColor(rgba(255, 69, 0, 0.5)));

    final Style TITLE = s -> s
            .flexGrow(1)
            .fontSize(px(14))
            .custom("outline", "none")
            .custom("word-break", "break-all");

    final Style ACTIONS = s -> s
            .display(Display.FLEX)
            .gap(px(10))
            .flexShrink(0);
}
