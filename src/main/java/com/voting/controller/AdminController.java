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

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private VoteService voteService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String adminDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/login";
        }
        model.addAttribute("candidates", voteService.getAllCandidates());
        model.addAttribute("users", userService.getAllUsers());
        return "admin";
    }

    @PostMapping("/addCandidate")
    public String addCandidate(@ModelAttribute Candidate candidate) {
        voteService.addCandidate(candidate);
        return "redirect:/admin";
    }

    @PostMapping("/deleteCandidate")
    public String deleteCandidate(@RequestParam Long id) {
        voteService.deleteCandidate(id);
        return "redirect:/admin";
    }

    @GetMapping("/results")
    public String viewResults(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/login";
        }
        model.addAttribute("results", voteService.getResults());
        return "result";
    }
}
