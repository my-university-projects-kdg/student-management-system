package be.kdg.programming5.controllers.mvc;

import be.kdg.programming5.service.SessionHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import javax.servlet.http.HttpServletRequest;


@Controller
public class SessionHistoryController {
    private final SessionHistoryService sessionHistoryService;

    @Autowired
    public SessionHistoryController(SessionHistoryService sessionHistoryService) {
        this.sessionHistoryService = sessionHistoryService;
    }

    @GetMapping("/history")
    public String handleRequestById(Model model, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
        model.addAttribute("sessions", sessionHistoryService.getSessionHistory());
        return "session_history";
    }
}
