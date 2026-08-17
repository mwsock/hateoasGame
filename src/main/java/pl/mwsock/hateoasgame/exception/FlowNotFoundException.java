package pl.mwsock.hateoasgame.exception;

public class FlowNotFoundException extends GameException {
    public FlowNotFoundException(String flowId) {
        super("BPMN flow not found: " + flowId);
    }
}