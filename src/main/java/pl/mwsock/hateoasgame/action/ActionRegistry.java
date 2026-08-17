package pl.mwsock.hateoasgame.action;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;
import pl.mwsock.hateoasgame.exception.GameException;
import pl.mwsock.hateoasgame.model.GameSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Rejestr i executor akcji. Automatycznie rejestruje wszystkie beany zaimplementowane GameAction.
 */
@Service
@Slf4j
public class ActionRegistry {
    
    private final Map<String, GameAction> actions;
    
    public ActionRegistry(ApplicationContext applicationContext) {
        this.actions = new HashMap<>();
        
        // Automatycznie odkryj i zarejestruj wszystkie GameAction beany
        Map<String, GameAction> actionBeans = applicationContext.getBeansOfType(GameAction.class);
        actionBeans.forEach((beanName, action) -> {
            actions.put(action.getActionId(), action);
            log.info("Registered game action: {} from bean {}", action.getActionId(), beanName);
        });
    }
    
    /**
     * Wykonaj akcję dla danej sesji gry
     */
    public void executeAction(String actionId, GameSession session, Map<String, Object> parameters) {
        GameAction action = actions.get(actionId);
        if (action == null) {
            throw new GameException("Action not found: " + actionId + 
                ". Available actions: " + actions.keySet());
        }
        
        if (!action.canExecute(session)) {
            log.warn("Action {} cannot be executed for session {}", actionId, session.getSessionId());
            return;
        }
        
        try {
            action.execute(session, parameters);
            log.debug("Action {} executed successfully for session {}", actionId, session.getSessionId());
        } catch (Exception e) {
            log.error("Error executing action {}: {}", actionId, e.getMessage(), e);
            throw new GameException("Failed to execute action: " + actionId, e);
        }
    }
    
    /**
     * Zwróć dostępne akcje dla danej sesji
     */
    public List<String> getAvailableActions(GameSession session) {
        return actions.values().stream()
            .filter(a -> a.canExecute(session))
            .map(GameAction::getActionId)
            .collect(Collectors.toList());
    }
    
    /**
     * Zwróć wszystkie zarejestrowane akcje
     */
    public List<String> getAllActions() {
        return List.copyOf(actions.keySet());
    }
}