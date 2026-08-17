package pl.mwsock.hateoasgame.action.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import pl.mwsock.hateoasgame.action.GameAction;
import pl.mwsock.hateoasgame.action.GameActionAnnotation;
import pl.mwsock.hateoasgame.model.GameSession;

import java.util.Map;

/**
 * Akcja inkrementująca licznik
 * Parametry: key (String) - nazwa zmiennej do inkrementacji
 */
@Component
@GameActionAnnotation("increment_counter")
@Slf4j
public class IncrementCounterAction implements GameAction {
    
    @Override
    public String getActionId() {
        return "increment_counter";
    }
    
    @Override
    public void execute(GameSession session, Map<String, Object> parameters) {
        String key = (String) parameters.get("key");
        
        if (key == null) {
            throw new IllegalArgumentException("increment_counter requires 'key' parameter");
        }
        
        String currentValue = session.getPlayerVariables().getOrDefault(key, "0");
        int value = Integer.parseInt(currentValue);
        session.getPlayerVariables().put(key, String.valueOf(value + 1));
        
        log.debug("Incremented counter {} to {} for session {}", key, value + 1, session.getSessionId());
    }
    
    @Override
    public boolean canExecute(GameSession session) {
        return true;
    }
}