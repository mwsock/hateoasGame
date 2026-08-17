package pl.mwsock.hateoasgame.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.mwsock.hateoasgame.model.BpmnFlowEntity;

@Repository
public interface BpmnFlowRepository extends JpaRepository<BpmnFlowEntity, String> {
}