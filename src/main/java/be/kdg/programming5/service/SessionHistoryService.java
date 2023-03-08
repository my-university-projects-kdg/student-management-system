package be.kdg.programming5.service;

import be.kdg.programming5.domain.SessionHistory;

import java.util.List;

public interface SessionHistoryService {
    List<SessionHistory> getSessionHistory();
    void addSessionToHistory(String url);
}
