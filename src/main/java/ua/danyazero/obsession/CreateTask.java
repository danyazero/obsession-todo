package ua.danyazero.obsession;

import ua.danyazero.obsession.api.Event;
import ua.danyazero.obsession.api.State;
import ua.danyazero.obsession.api.Text;
import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.dom.HTMLInputElement;
import ua.danyazero.obsession.api.style.*;
import ua.danyazero.obsession.api.view.ReactiveView;

import java.util.function.Consumer;

import static ua.danyazero.obsession.api.elements.ReactiveElements.*;
import static ua.danyazero.obsession.api.style.Css.*;

public class CreateTask implements ReactiveComponent {

    Consumer<String> action;

    @State String draft;

    public CreateTask(Consumer<String> action) {
        this.action = action;
    }

    void update(Event<HTMLInputElement> e) {
        draft = e.target.value;
    }

    void create() {
        action.accept(draft);
        draft = "";
    }

    @Override
    public ReactiveView render() {
        return div(it -> it.style(ROW),
                input(it -> it.style(FIELD).placeholder("Enter new task...").value(draft).onKeyUp(this::update)),
                button(it -> it.style(BUTTON).onClick(this::create),
                        span(Text.of("Add"))
                )
        );
    }

    final Style ROW = s -> s
            .display(Display.FLEX)
            .gap(px(10));

    final Style FIELD = s -> s
            .boxSizing(BoxSizing.BORDER_BOX)
            .margin(px(0))
            .flexGrow(1)
            .padding(px(12), px(14))
            .custom("background-color", "transparent")
            .border(px(1), BorderStyle.SOLID, rgba(165, 201, 202, 0.4))
            .color(hex("#a5c9ca"))
            .fontFamily(CssWide.INHERIT)
            .fontSize(px(14))
            .custom("outline", "none")
            .placeholder(st -> st.color(rgba(165, 201, 202, 0.4)))
            .disabled(st -> st.opacity(0.5));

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
            .custom("outline", "none");

}
