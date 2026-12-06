package ua.danyazero.obsession;

import ua.danyazero.obsession.api.Text;
import ua.danyazero.obsession.api.component.ReactiveComponent;
import ua.danyazero.obsession.api.style.*;
import ua.danyazero.obsession.api.view.ReactiveView;

import static ua.danyazero.obsession.api.elements.ReactiveElements.div;
import static ua.danyazero.obsession.api.style.Css.*;

public class EmptyTasks implements ReactiveComponent {

    String message;

    public EmptyTasks(String message) {
        this.message = message;
    }

    @Override
    public ReactiveView render() {
        return div(it -> it.style(EMPTY), Text.of(message));
    }

    final Style EMPTY = s -> s
            .boxSizing(BoxSizing.BORDER_BOX)
            .minHeight(px(40))
            .padding(px(30), px(0))
            .textAlign(TextAlign.CENTER)
            .fontSize(px(12))
            .color(rgba(165, 201, 202, 0.4))
            .custom("letter-spacing", "1px");
}
