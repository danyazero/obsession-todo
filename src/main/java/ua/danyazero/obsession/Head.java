package ua.danyazero.obsession;

import ua.danyazero.obsession.api.component.StaticComponent;
import ua.danyazero.obsession.api.view.StaticView;

import static ua.danyazero.obsession.api.elements.StaticElements.link;

public class Head implements StaticComponent {
    @Override
    public StaticView render() {
        return link(it -> it
                .rel("stylesheet")
                .href("https://fonts.googleapis.com/css2?family=Share+Tech+Mono&display=swap")
        );
    }
}
