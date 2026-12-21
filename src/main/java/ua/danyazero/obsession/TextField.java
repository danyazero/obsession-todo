package ua.danyazero.obsession;

import ua.danyazero.obsession.api.Bound;
import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.style.*;
import ua.danyazero.obsession.api.view.ReactiveView;

import static ua.danyazero.obsession.api.elements.ReactiveElements.input;
import static ua.danyazero.obsession.api.style.Css.*;

public class TextField implements ReactiveComponent {

    @Bound String value;
    String placeholder;

    public TextField(String value, String placeholder) {
        this.value = value;
        this.placeholder = placeholder;
    }

    @Override
    public ReactiveView render() {
        return input(it -> it
                .style(FIELD)
                .placeholder(placeholder)
                .value(value)
                .onKeyUp(e -> value = e.target.value));
    }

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
}
