package pl.mwsock.hateoasgame.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.mwsock.hateoasgame.model.GameStateHistory;

import java.util.List;

@Repository
public interface GameStateHistoryRepository extends JpaRepository<GameStateHistory, Long> {
    List<GameStateHistory> findBySessionIdOrderByTimestampDesc(String sessionId);
}