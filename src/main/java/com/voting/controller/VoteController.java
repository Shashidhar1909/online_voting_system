package com.voting.controller;

import com.voting.model.Candidate;
import com.voting.model.User;
import com.voting.service.UserService;
import com.voting.service.VoteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dashboard")
public class VoteController {

    @Autowired
    private VoteService voteService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        // Refresh user status from DB
        User updatedUser = userService.getUserById(user.getId());
        session.setAttribute("user", updatedUser);
        model.addAttribute("user", updatedUser);
        return "dashboard";
    }

    @GetMapping("/vote")
    public String votePage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.isVoted()) {
            return "redirect:/dashboard";
        }
        List<Candidate> candidates = voteService.getAllCandidates();
        model.addAttribute("candidates", candidates);
        return "vote";
    }

    @PostMapping("/vote")
    public String castVote(@RequestParam Long candidateId, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        try {
            voteService.castVote(user.getId(), candidateId);
            return "redirect:/dashboard";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "vote";
        }
    }
}
