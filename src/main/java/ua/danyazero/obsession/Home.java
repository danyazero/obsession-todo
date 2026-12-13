package ua.danyazero.obsession;

import ua.danyazero.obsession.api.*;
import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.list.ReactiveList;
import ua.danyazero.obsession.api.style.*;
import ua.danyazero.obsession.api.view.HeadView;
import ua.danyazero.obsession.api.view.ReactiveView;

import static ua.danyazero.obsession.api.elements.HeadElements.*;
import static ua.danyazero.obsession.api.elements.ReactiveElements.*;
import static ua.danyazero.obsession.api.style.Css.*;

@Page(path = "/")
public class Home implements ReactiveComponent {

    @State
    ReactiveList<Task> tasks;

    @Load
    void load(TasksService tasksService) {
        tasks = ReactiveList.copyOf(tasksService.getTasks());
    }

    @Head
    HeadView head() {
        return headOf(
                title("Todo (" + tasks.size() + ")"),
                link(it -> it
                        .rel("stylesheet")
                        .href("https://fonts.googleapis.com/css2?family=Share+Tech+Mono&display=swap")
                )
        );
    }

    @Override
    public ReactiveView render() {
        return div(it -> it.style(SCREEN),
                div(it -> it.style(APP),
                        h1(it -> it.style(TITLE), Text.of("Obsession tasks")),
                        div(it -> it.style(SUBTITLE), Text.of("// manage active operations")),
                        new Tasks(tasks, task -> tasks.add(task), tasks.size() + 1),
                        new Corners(20, -2, true)
                )
        );
    }

    final Style SCREEN = s -> s
            .margin(px(-8))
            .boxSizing(BoxSizing.BORDER_BOX)
            .minHeight(vh(100))
            .display(Display.FLEX)
            .justifyContent(JustifyContent.CENTER)
            .padding(px(60), px(20))
            .backgroundColor(hex("#1b2430"))
            .fontFamily(family("Share Tech Mono"), GenericFamily.MONOSPACE)
            .color(hex("#a5c9ca"));

    final Style APP = s -> s
            .boxSizing(BoxSizing.BORDER_BOX)
            .position(Position.RELATIVE)
            .width(percent(100))
            .maxWidth(px(560))
            .padding(px(36), px(40), px(40), px(40))
            .border(px(1), BorderStyle.SOLID, rgba(165, 201, 202, 0.25));

    final Style TITLE = s -> s
            .margin(px(0), px(0), px(4), px(0))
            .fontSize(px(15))
            .custom("letter-spacing", "4px")
            .textTransform(TextTransform.UPPERCASE)
            .color(hex("#ff4500"));

    final Style SUBTITLE = s -> s
            .margin(px(0), px(0), px(28), px(0))
            .fontSize(px(12))
            .color(rgba(165, 201, 202, 0.5))
            .custom("letter-spacing", "1px");
}
