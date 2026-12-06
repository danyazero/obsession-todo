package ua.danyazero.obsession;

import ua.danyazero.obsession.api.State;
import ua.danyazero.obsession.api.Text;
import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.list.ReactiveList;
import ua.danyazero.obsession.api.style.*;
import ua.danyazero.obsession.api.view.ReactiveView;

import static ua.danyazero.obsession.api.elements.ReactiveElements.div;
import static ua.danyazero.obsession.api.elements.ReactiveElements.span;
import static ua.danyazero.obsession.api.style.Css.*;

public class Tasks implements ReactiveComponent {

    @State
    ReactiveList<Task> tasks = ReactiveList.of(
            new Task(0, "Create awesome framework", true),
            new Task(1, "Get a job", false)
    );
    @State int counter;

    @Override
    public ReactiveView render() {
        return div(it -> it.style(ROOT),
                new CreateTask(v -> tasks.add(new Task(counter++, v, false))),
                div(it -> it.style(LIST),
                        tasks.each(Task::id, TaskRow::new)
                                .empty(new EmptyTasks("// no active tasks. add one above."))
                ),
                div(it -> it.style(STATS),
                        span(Text.of(tasks.count(it -> true) + " tasks"))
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
