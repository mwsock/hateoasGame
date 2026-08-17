package pl.mwsock.hateoasgame.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BpmnTransition {
    
    @JsonProperty("transitionId")
    private String transitionId;
    
    @JsonProperty("fromStateId")
    private String fromStateId;
    
    @JsonProperty("toStateId")
    private String toStateId;
    
    @JsonProperty("description")
    private String description;
    
    @JsonProperty("condition")
    private String condition;
    
    @JsonProperty("actions")
    private List<ActionDefinition> actions;
}