package pl.mwsock.hateoasgame.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "game_state_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameStateHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "session_id", nullable = false)
    private String sessionId;
    
    @Column(nullable = false)
    private String levelId;
    
    @Column(nullable = false)
    private String stateId;
    
    @Lob
    @Column(columnDefinition = "CLOB")
    private String variablesSnapshot;
    
    @CreationTimestamp
    private LocalDateTime timestamp;
}