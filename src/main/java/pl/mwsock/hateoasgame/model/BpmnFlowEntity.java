package pl.mwsock.hateoasgame.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "bpmn_flows")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BpmnFlowEntity {
    
    @Id
    @Column(length = 100)
    private String flowId;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String initialLevelId;
    
    @Lob
    @Column(columnDefinition = "CLOB", nullable = false)
    private String flowDefinition;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}