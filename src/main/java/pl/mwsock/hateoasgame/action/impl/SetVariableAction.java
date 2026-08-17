package pl.mwsock.hateoasgame.action.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import pl.mwsock.hateoasgame.action.GameAction;
import pl.mwsock.hateoasgame.action.GameActionAnnotation;
import pl.mwsock.hateoasgame.model.GameSession;

import java.util.Map;

/**
 * Akcja ustawiająca zmienną gry
 * Parametry: key (String), value (String/Object)
 */
@Component
@GameActionAnnotation("set_variable")
@Slf4j
public class SetVariableAction implements GameAction {
    
    @Override
    public String getActionId() {
        return "set_variable";
    }
    
    @Override
    public void execute(GameSession session, Map<String, Object> parameters) {
        String key = (String) parameters.get("key");
        Object value = parameters.get("value");
        
        if (key == null) {
            throw new IllegalArgumentException("set_variable requires 'key' parameter");
        }
        
        session.getPlayerVariables().put(key, String.valueOf(value));
        log.debug("Set variable {} = {} for session {}", key, value, session.getSessionId());
    }
    
    @Override
    public boolean canExecute(GameSession session) {
        return true;
    }
}