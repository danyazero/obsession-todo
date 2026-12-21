package ua.danyazero.obsession;

import ua.danyazero.obsession.api.Text;
import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.list.ReactiveList;
import ua.danyazero.obsession.api.style.*;
import ua.danyazero.obsession.api.view.ReactiveView;

import java.util.function.Consumer;

import static ua.danyazero.obsession.api.elements.ReactiveElements.div;
import static ua.danyazero.obsession.api.elements.ReactiveElements.span;
import static ua.danyazero.obsession.api.style.Css.*;

public class Tasks implements ReactiveComponent {

    ReactiveList<Task> tasks;
    Consumer<Task> create;

    public Tasks(ReactiveList<Task> tasks, Consumer<Task> create) {
        this.tasks = tasks;
        this.create = create;
    }

    @Override
    public ReactiveView render() {
        return div(it -> it.style(ROOT),
                new CreateTask(task -> create.accept(task)),
                div(it -> it.style(LIST),
                        tasks.each(Task::id, TaskRow::new)
                                .empty(new EmptyTasks("// no active tasks. add one above."))
                ),
                div(it -> it.style(STATS),
                        span(Text.of(tasks.size() + " tasks")),
                        span(Text.of(tasks.count(t -> t.isDone()) + " done"))
                )
        );
    }

    final Style ROOT = s -> s
            .display(Display.FLEX)
            .flexDirection(FlexDirection.COLUMN)
            .rowGap(px(24));

    final Style LIST = s -> s
            .display(Display.FLEX)
            .flexDirection(FlexDirection.COLUMN)
            .rowGap(px(10))
            .minHeight(px(40));

    final Style STATS = s -> s
            .display(Display.FLEX)
            .justifyContent(JustifyContent.SPACE_BETWEEN)
            .paddingTop(px(16))
            .borderTop(px(1), BorderStyle.SOLID, rgba(165, 201, 202, 0.18))
            .fontSize(px(11))
            .color(rgba(165, 201, 202, 0.4))
            .custom("letter-spacing", "1px");
}
