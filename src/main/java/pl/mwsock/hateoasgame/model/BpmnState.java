package pl.mwsock.hateoasgame.model;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.LinkedHashMap;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BpmnState {
    
    @JsonProperty("stateId")
    private String stateId;
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("description")
    private String description;
    
    @JsonProperty("stateType")
    private String stateType;
    
    @JsonAnySetter
    private Map<String, Object> properties = new LinkedHashMap<>();
}