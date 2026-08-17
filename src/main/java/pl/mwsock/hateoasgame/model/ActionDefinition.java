package pl.mwsock.hateoasgame.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActionDefinition {
    
    @JsonProperty("actionId")
    private String actionId;
    
    @JsonProperty("parameters")
    private Map<String, Object> parameters;
}