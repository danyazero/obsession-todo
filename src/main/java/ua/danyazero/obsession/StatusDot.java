package ua.danyazero.obsession;

import ua.danyazero.obsession.api.action.Handler;
import ua.danyazero.obsession.api.action.ServerHandler;
import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.style.*;
import ua.danyazero.obsession.api.view.ReactiveView;

import static ua.danyazero.obsession.api.elements.ReactiveElements.div;
import static ua.danyazero.obsession.api.style.Css.*;

public class StatusDot implements ReactiveComponent {

    boolean status;
    Handler action;

    public <A> StatusDot(boolean status, ServerHandler<A> action) {
        this.status = status;
        this.action = action;
    }

    @Override
    public ReactiveView render() {
        return div(it -> it.style(DOT).onClick(action));
    }

    final Style DOT = s -> s
            .boxSizing(BoxSizing.BORDER_BOX)
            .flexShrink(0)
            .width(px(16))
            .height(px(16))
            .position(Position.RELATIVE)
            .cursor(Cursor.POINTER)
            .border(px(2), BorderStyle.SOLID, hex("#a5c9ca"))
            .when(status,
                    st -> st.borderColor(hex("#ff4500"))
            )
            .before(fill -> fill
                    .custom("content", "''")
                    .position(Position.ABSOLUTE)
                    .inset(px(2))
                    .when(status,
                            st -> st
                                    .opacity(1.0)
                                    .backgroundColor(hex("#ff4500")),
                            st -> st
                                    .opacity(0.0)
                    )
            );
}
