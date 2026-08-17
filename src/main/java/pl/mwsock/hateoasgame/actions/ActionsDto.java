package pl.mwsock.hateoasgame.actions;

import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.RepresentationModel;

@Getter
@Setter
public class ActionsDto extends RepresentationModel<ActionsDto> {
    private String actionName;

    public ActionsDto(String actionName, Link link) {
        this.actionName = actionName;
        this.add(link);
    }

    public static class ActionBuilder {
        private String actionName;
        private Link link;

        public ActionBuilder(String actionName, Link link) {
            this.actionName = actionName;
            this.link = link;
        }

        public ActionsDto build() {
            return new ActionsDto(actionName, link);
        }
    }
}