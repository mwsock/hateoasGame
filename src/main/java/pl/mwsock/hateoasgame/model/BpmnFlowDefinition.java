package pl.mwsock.hateoasgame.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BpmnFlowDefinition {
    
    @JsonProperty("flowId")
    private String flowId;
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("levels")
    private List<LevelDefinition> levels;
    
    public LevelDefinition getLevel(String levelId) {
        return levels.stream()
            .filter(l -> l.getLevelId().equals(levelId))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Level not found: " + levelId));
    }
    
    public List<String> getLevelIds() {
        return levels.stream().map(LevelDefinition::getLevelId).collect(Collectors.toList());
    }
    
    public String getNextLevelId(String currentLevelId) {
        List<String> levelIds = getLevelIds();
        int currentIndex = levelIds.indexOf(currentLevelId);
        if (currentIndex >= 0 && currentIndex < levelIds.size() - 1) {
            return levelIds.get(currentIndex + 1);
        }
        return null;
    }
}