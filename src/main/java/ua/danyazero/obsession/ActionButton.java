package ua.danyazero.obsession;

import ua.danyazero.obsession.api.Text;
import ua.danyazero.obsession.api.action.Handler;
import ua.danyazero.obsession.api.action.ServerHandler;
import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.style.*;
import ua.danyazero.obsession.api.view.ReactiveView;

import static ua.danyazero.obsession.api.elements.ReactiveElements.*;
import static ua.danyazero.obsession.api.style.Css.*;

public class ActionButton implements ReactiveComponent {

    String label;
    Handler action;

    public <A> ActionButton(String label, ServerHandler<A> action) {
        this.label = label;
        this.action = action;
    }

    @Override
    public ReactiveView render() {
        return button(it -> it.style(BUTTON).onClick(action),
                span(Text.of(label))
        );
    }

    final Style BUTTON = s -> s
            .boxSizing(BoxSizing.BORDER_BOX)
            .margin(px(0))
            .position(Position.RELATIVE)
            .padding(px(4))
            .custom("background-color", "transparent")
            .border(BorderStyle.NONE)
            .color(rgba(165, 201, 202, 0.5))
            .fontFamily(CssWide.INHERIT)
            .fontSize(px(13))
            .cursor(Cursor.POINTER)
            .custom("outline", "none")
            .hover(st -> st.color(hex("#ff4500")));

}
