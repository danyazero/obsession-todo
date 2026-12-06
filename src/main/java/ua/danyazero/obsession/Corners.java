package ua.danyazero.obsession;

import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.style.*;
import ua.danyazero.obsession.api.view.ReactiveView;

import static ua.danyazero.obsession.api.elements.ReactiveElements.div;
import static ua.danyazero.obsession.api.style.Css.*;

public class Corners implements ReactiveComponent {

    static final Group CARD = new Group();

    int size;
    int offset;
    boolean visible;

    public Corners(int size, int offset, boolean visible) {
        this.size = size;
        this.offset = offset;
        this.visible = visible;
    }

    @Override
    public ReactiveView render() {
        return div(it -> it.style(FRAME),
                div(it -> it.style(TOP_LEFT)),
                div(it -> it.style(TOP_RIGHT)),
                div(it -> it.style(BOTTOM_LEFT)),
                div(it -> it.style(BOTTOM_RIGHT))
        );
    }

    final Style FRAME = s -> s
            .position(Position.ABSOLUTE)
            .inset(px(0))
            .custom("pointer-events", "none");

    final Style CORNER = s -> s
            .boxSizing(BoxSizing.BORDER_BOX)
            .position(Position.ABSOLUTE)
            .width(px(size))
            .height(px(size))
            .border(px(2), BorderStyle.SOLID, hex("#ff4500"))
            .when(visible,
                    st -> st.opacity(1.0),
                    st -> st.opacity(0.0)
            )
            .groupHover(CARD, st -> st.opacity(1.0));

    final Style TOP_LEFT = s -> s
            .include(CORNER)
            .top(px(offset))
            .left(px(offset))
            .borderRight(BorderStyle.NONE)
            .borderBottom(BorderStyle.NONE);

    final Style TOP_RIGHT = s -> s
            .include(CORNER)
            .top(px(offset))
            .right(px(offset))
            .borderLeft(BorderStyle.NONE)
            .borderBottom(BorderStyle.NONE);

    final Style BOTTOM_LEFT = s -> s
            .include(CORNER)
            .bottom(px(offset))
            .left(px(offset))
            .borderRight(BorderStyle.NONE)
            .borderTop(BorderStyle.NONE);

    final Style BOTTOM_RIGHT = s -> s
            .include(CORNER)
            .bottom(px(offset))
            .right(px(offset))
            .borderLeft(BorderStyle.NONE)
            .borderTop(BorderStyle.NONE);
}
