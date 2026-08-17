package pl.mwsock.hateoasgame.action;

import pl.mwsock.hateoasgame.model.GameSession;

import java.util.Map;

/**
 * Interface dla akcji które mogą być wykonane w grze.
 * Każda implementacja reprezentuje konkretne zachowanie (np. unlock_door, defeat_enemy).
 */
public interface GameAction {
    
    /**
     * @return Unikalny identyfikator akcji (np. "defeat_boss")
     */
    String getActionId();
    
    /**
     * Wykonaj akcję w kontekście sesji gry
     * @param session Sesja gry
     * @param parameters Parametry akcji z definicji BPMN
     */
    void execute(GameSession session, Map<String, Object> parameters);
    
    /**
     * Sprawdź czy akcja może być wykonana dla danej sesji
     * @param session Sesja gry
     * @return true jeśli akcja można wykonać
     */
    boolean canExecute(GameSession session);
}