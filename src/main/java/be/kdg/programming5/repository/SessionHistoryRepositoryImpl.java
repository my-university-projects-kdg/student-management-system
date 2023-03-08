package be.kdg.programming5.repository;

import be.kdg.programming5.domain.SessionHistory;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class SessionHistoryRepositoryImpl implements SessionHistoryRepository {
    List<SessionHistory> sessionHistoryList = new ArrayList<>();

    public List<SessionHistory> findSessionHistory() {
        return sessionHistoryList;
    }

}
