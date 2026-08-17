package pl.mwsock.hateoasgame.action.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import pl.mwsock.hateoasgame.action.GameAction;
import pl.mwsock.hateoasgame.action.GameActionAnnotation;
import pl.mwsock.hateoasgame.model.GameSession;

import java.util.Map;

/**
 * Akcja logująca event
 * Parametry: message (String) - wiadomość do zalogowania
 */
@Component
@GameActionAnnotation("log_event")
@Slf4j
public class LogEventAction implements GameAction {
    
    @Override
    public String getActionId() {
        return "log_event";
    }
    
    @Override
    public void execute(GameSession session, Map<String, Object> parameters) {
        String message = (String) parameters.getOrDefault("message", "Unknown event");
        log.info("EVENT [{}]: {}", session.getSessionId(), message);
    }
    
    @Override
    public boolean canExecute(GameSession session) {
        return true;
    }
}