package pl.mwsock.hateoasgame.actions;

import org.springframework.hateoas.Link;
import org.springframework.stereotype.Service;
import pl.mwsock.hateoasgame.level.AbstractLevelController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class ActionService {

    public Link createActionLink(String urlPrefix, Actions action) {
        Link link = switch (action) {
            case LOOK_AROUND -> linkTo(methodOn(AbstractLevelController.class).lookAround()).withSelfRel();
            case GO_FORWARD -> linkTo(methodOn(AbstractLevelController.class).goForward()).withSelfRel();
            case GO_BACKWARD -> linkTo(methodOn(AbstractLevelController.class).goBackward()).withSelfRel();
            case TURN_LEFT -> linkTo(methodOn(AbstractLevelController.class).turnLeft()).withSelfRel();
            case TURN_RIGHT -> linkTo(methodOn(AbstractLevelController.class).turnRight()).withSelfRel();
            case INSPECT -> linkTo(methodOn(AbstractLevelController.class).inspect()).withSelfRel();
            default -> throw new IllegalArgumentException("Unknown action type");
        };
        return Link.of(addPrefixToUrl(urlPrefix, link), link.getRel())
                .withType("GET")
                .withName(action.getAction());
    }

    private String addPrefixToUrl(String urlPrefix, Link link) {
        return link.getHref().replace("action", urlPrefix + "/action");
    }
}