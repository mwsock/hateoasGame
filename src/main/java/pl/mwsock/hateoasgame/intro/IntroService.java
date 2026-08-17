package pl.mwsock.hateoasgame.intro;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import pl.mwsock.hateoasgame.actions.ActionService;
import pl.mwsock.hateoasgame.actions.ActionsDto;
import pl.mwsock.hateoasgame.greetings.GreetingController;
import pl.mwsock.hateoasgame.level.Level;
import pl.mwsock.hateoasgame.level.LevelDto;
import pl.mwsock.hateoasgame.level.LevelServiceInterface;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import static pl.mwsock.hateoasgame.actions.Actions.*;

@Service
public class IntroService implements LevelServiceInterface {
    private final ActionService actionService;
    private Level level;
    private LevelDto levelDto;

    @Value("${intro.level.prefix}")
    private String prefix;
    @Value("${intro.level.name}")
    private String levelName;
    @Value("${intro.level.description}")
    private String levelDescription;
    @Value("${intro.level.description.town}")
    private String levelDescriptionTown;

    public IntroService(ActionService actionService) {
        this.actionService = actionService;
    }

    @Override
    public LevelDto start(String name) {
        level = new Level(levelName, levelDescription, name);
        levelDto = new LevelDto();
        levelDto.setDescription(level.getDescription());
        levelDto.getActions().add(new ActionsDto.ActionBuilder(
                LOOK_AROUND.getAction(),
                actionService.createActionLink(prefix, LOOK_AROUND)
        ).build());
        levelDto.getActions().add(new ActionsDto.ActionBuilder(
                GO_FORWARD.getAction(),
                actionService.createActionLink(prefix, GO_FORWARD)
        ).build());
        levelDto.getActions().add(new ActionsDto.ActionBuilder(
                GO_BACKWARD.getAction(),
                actionService.createActionLink(prefix, GO_BACKWARD)
        ).build());
        return levelDto;
    }

    @Override
    public LevelDto lookAround() {
        levelDto.setDescription("Widzisz ciekawą rzecz.");
        levelDto.getActions().clear();
        levelDto.getActions().add(new ActionsDto.ActionBuilder(
                INSPECT.getAction(),
                actionService.createActionLink(prefix, INSPECT)
        ).build());
        return levelDto;
    }

    @Override
    public LevelDto inspect() {
        levelDto.setDescription("Oglądana rzecz jest ciekawa");
        levelDto.getActions().clear();
        levelDto.getActions().add(new ActionsDto.ActionBuilder(
                LOOK_AROUND.getAction(),
                actionService.createActionLink(prefix, LOOK_AROUND)
        ).build());
        levelDto.getActions().add(new ActionsDto.ActionBuilder(
                GO_FORWARD.getAction(),
                actionService.createActionLink(prefix, GO_FORWARD)
        ).build());
        return levelDto;
    }

    @Override
    public LevelDto goForward() {
        levelDto.setDescription(levelDescriptionTown);
        levelDto.getActions().clear();
        levelDto.getActions().add(new ActionsDto.ActionBuilder(
                GO_FORWARD.getAction(),
                actionService.createActionLink(prefix, GO_FORWARD)
        ).build());
        levelDto.add(linkTo(methodOn(IntroController.class).completeLeve())
                .withSelfRel()
                .withType("GET"));
        return levelDto;
    }

    @Override
    public LevelDto goBackward() {
        levelDto.setDescription("You move backward.");
        levelDto.getActions().clear();
        levelDto.getActions().add(new ActionsDto.ActionBuilder(
                GO_FORWARD.getAction(),
                actionService.createActionLink(prefix, GO_FORWARD)
        ).build());
        return levelDto;
    }

    @Override
    public LevelDto turnLeft() {
        levelDto.setDescription("You turn left.");
        levelDto.getActions().clear();
        levelDto.getActions().add(new ActionsDto.ActionBuilder(
                LOOK_AROUND.getAction(),
                actionService.createActionLink(prefix, LOOK_AROUND)
        ).build());
        return levelDto;
    }

    @Override
    public LevelDto turnRight() {
        levelDto.setDescription("You turn right.");
        levelDto.getActions().clear();
        levelDto.getActions().add(new ActionsDto.ActionBuilder(
                LOOK_AROUND.getAction(),
                actionService.createActionLink(prefix, LOOK_AROUND)
        ).build());
        return levelDto;
    }

    public LevelDto completeLevel() {
        levelDto.setDescription("Idziesz do miasta");
        levelDto.getActions().clear();
        levelDto.add(linkTo(methodOn(GreetingController.class).exitGame())
                .withSelfRel()
                .withType("GET"));
        return levelDto;
    }
}