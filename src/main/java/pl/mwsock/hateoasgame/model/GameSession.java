package pl.mwsock.hateoasgame.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "game_sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameSession {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String sessionId;
    
    @Column(nullable = false)
    private String flowId;
    
    @Column(nullable = false)
    private String currentLevelId;
    
    @Column(nullable = false)
    private String currentStateId;
    
    @Column(nullable = false)
    private Integer completedLevels;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id")
    private List<GameStateHistory> history;
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "game_session_variables", joinColumns = @JoinColumn(name = "session_id"))
    @MapKeyColumn(name = "var_key")
    @Column(name = "var_value")
    private Map<String, String> playerVariables;
    
    public GameSession(String flowId, String initialLevelId) {
        this.flowId = flowId;
        this.currentLevelId = initialLevelId;
        this.completedLevels = 0;
        this.playerVariables = new HashMap<>();
        this.history = new ArrayList<>();
    }
}