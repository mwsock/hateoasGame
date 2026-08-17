package pl.mwsock.hateoasgame.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.mwsock.hateoasgame.model.GameSession;

import java.util.List;

@Repository
public interface GameSessionRepository extends JpaRepository<GameSession, String> {
    List<GameSession> findByFlowId(String flowId);
}