package com.pa.agent.config;

import com.pa.agent.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ChatRepository extends JpaRepository<ChatMessage, Long> {
    @Query("SELECT c FROM ChatMessage c ORDER BY c.timestamp DESC LIMIT 30")
    List<ChatMessage> findRecentMessages();
}
