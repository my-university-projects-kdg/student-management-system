package be.kdg.programming5.controllers.mvc;

import be.kdg.programming5.controllers.mvc.viewmodels.GroupViewModel;
import be.kdg.programming5.service.GroupService;
import be.kdg.programming5.service.SessionHistoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@Controller
@Slf4j
public class GroupController {
    private final GroupService groupService;
    private final SessionHistoryService sessionHistoryService;

    @Autowired
    public GroupController(GroupService groupService, SessionHistoryService sessionHistoryService) {
        this.groupService = groupService;
        this.sessionHistoryService = sessionHistoryService;
    }

    @GetMapping("/group")
    public String viewAllStudents(Model model, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
        model.addAttribute("groups", groupService.getAllGroup());
        model.addAttribute("group", new GroupViewModel());

        log.info("controller is running viewAllStudents!");
        return "groups";

    }

    @PostMapping(value = "/group")
    public String processAddGroup(@Valid @ModelAttribute("group")
                                      GroupViewModel courseViewModel,
                                      BindingResult errors, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
        if (errors.hasErrors()) {
            errors.getAllErrors().forEach(error -> log.error(error.toString()));
            return   "groups";
        } else {
            groupService.addGroup(courseViewModel.getName(), courseViewModel.getSeats());
            return "redirect:/group";
        }
    }


}
