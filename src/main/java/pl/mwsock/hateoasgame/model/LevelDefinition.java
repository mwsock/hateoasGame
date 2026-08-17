package pl.mwsock.hateoasgame.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LevelDefinition {
    
    @JsonProperty("levelId")
    private String levelId;
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("description")
    private String description;
    
    @JsonProperty("levelType")
    private String levelType;
    
    @JsonProperty("isGenerative")
    private Boolean isGenerative;
    
    @JsonProperty("states")
    private List<BpmnState> states;
    
    @JsonProperty("transitions")
    private List<BpmnTransition> transitions;
    
    @JsonAnySetter
    private Map<String, Object> properties = new LinkedHashMap<>();
    
    public BpmnState getState(String stateId) {
        return states.stream()
            .filter(s -> s.getStateId().equals(stateId))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("State not found: " + stateId));
    }
    
    public List<BpmnTransition> getAvailableTransitions(String currentStateId) {
        return transitions.stream()
            .filter(t -> t.getFromStateId().equals(currentStateId))
            .toList();
    }
    
    public BpmnState getFirstState() {
        return states.stream().findFirst()
            .orElseThrow(() -> new IllegalArgumentException("No states defined"));
    }
}