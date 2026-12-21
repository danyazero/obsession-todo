package ua.danyazero.obsession;

import ua.danyazero.obsession.api.State;
import ua.danyazero.obsession.api.Text;
import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.style.*;
import ua.danyazero.obsession.api.view.ReactiveView;

import java.util.function.Consumer;

import static ua.danyazero.obsession.api.action.HandlerStatus.*;
import static ua.danyazero.obsession.api.elements.ReactiveElements.*;
import static ua.danyazero.obsession.api.style.Css.*;

public class CreateTask implements ReactiveComponent {

    Consumer<Task> action;

    @State String draft = "";

    public CreateTask(Consumer<Task> action) {
        this.action = action;
    }

    void create(TasksService service) {
        var text = draft;
        draft = "";
        try {
            action.accept(service.createTask(text));
        } catch (Exception failure) {
            draft = text;
        }
    }

    @Override
    public ReactiveView render() {
        return div(it -> it.style(COLUMN),
                div(it -> it.style(ROW),
                        new TextField(draft, "Enter new task..."),
                        button(it -> it.style(BUTTON).disabled(isPending(this::create)).onClick(this::create),
                                span(Text.of("Add"))
                        )
                ),
                isFailed(this::create) ? div(it -> it.style(ERROR), Text.of("// " + errorOf(this::create))) : null
        );
    }

    final Style COLUMN = s -> s
            .display(Display.FLEX)
            .flexDirection(FlexDirection.COLUMN)
            .rowGap(px(8));

    final Style ROW = s -> s
            .display(Display.FLEX)
            .gap(px(10));

    final Style BUTTON = s -> s
            .boxSizing(BoxSizing.BORDER_BOX)
            .margin(px(0))
            .position(Position.RELATIVE)
            .padding(px(0), px(22))
            .custom("background-color", "transparent")
            .border(px(1), BorderStyle.SOLID, hex("#ff4500"))
            .color(hex("#ff4500"))
            .fontFamily(CssWide.INHERIT)
            .fontSize(px(13))
            .custom("letter-spacing", "2px")
            .textTransform(TextTransform.UPPERCASE)
            .whiteSpace(WhiteSpace.NOWRAP)
            .cursor(Cursor.POINTER)
            .custom("outline", "none")
            .disabled(st -> st.opacity(0.5).cursor(Cursor.WAIT));

    final Style ERROR = s -> s
            .fontSize(px(12))
            .color(hex("#ff4500"))
            .custom("letter-spacing", "1px");
}
