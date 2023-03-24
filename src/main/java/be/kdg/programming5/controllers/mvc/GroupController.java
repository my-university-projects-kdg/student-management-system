package be.kdg.programming5.controllers.mvc;

import be.kdg.programming5.controllers.mvc.viewmodels.GroupViewModel;
import be.kdg.programming5.service.GroupService;
import be.kdg.programming5.service.SessionHistoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;

@Controller
@Slf4j
@RequestMapping("/groups")
public class GroupController {
    private final GroupService groupService;
    private final SessionHistoryService sessionHistoryService;

    @Autowired
    public GroupController(GroupService groupService, SessionHistoryService sessionHistoryService) {
        this.groupService = groupService;
        this.sessionHistoryService = sessionHistoryService;
    }

    @GetMapping()
    public String showGroupList(Model model, HttpServletRequest request) {
        sessionHistoryService.addSessionToHistory(request.getRequestURI());
        model.addAttribute("groups", groupService.getAllGroup());
        model.addAttribute("group", new GroupViewModel());
        log.info("controller is running viewAllStudents!");
        return "groups";
    }

    @GetMapping("add")
    public ModelAndView newGroup() {
        var mav = new ModelAndView();
        mav.setViewName("add_group");
        return mav;
    }


}
