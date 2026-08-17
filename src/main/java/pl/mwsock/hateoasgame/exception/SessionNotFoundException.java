package pl.mwsock.hateoasgame.exception;

public class SessionNotFoundException extends GameException {
    public SessionNotFoundException(String sessionId) {
        super("Game session not found: " + sessionId);
    }
}