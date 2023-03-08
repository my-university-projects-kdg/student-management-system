package be.kdg.programming5.repository;


import be.kdg.programming5.domain.SessionHistory;

import java.util.List;

public interface SessionHistoryRepository {
    List<SessionHistory> findSessionHistory();
}
