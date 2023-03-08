package be.kdg.programming5.service;

import be.kdg.programming5.domain.SessionHistory;
import be.kdg.programming5.repository.SessionHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionHistoryServiceImpl implements SessionHistoryService {
    private final SessionHistoryRepository sessionHistoryRepository;

    @Autowired
    public SessionHistoryServiceImpl(SessionHistoryRepository sessionHistoryRepository) {
        this.sessionHistoryRepository = sessionHistoryRepository;
    }

    @Override
    public List<SessionHistory> getSessionHistory() {
        return sessionHistoryRepository.findSessionHistory();
    }

    @Override
    public void addSessionToHistory(String url) {
        getSessionHistory().add(new SessionHistory(url));
    }
}
