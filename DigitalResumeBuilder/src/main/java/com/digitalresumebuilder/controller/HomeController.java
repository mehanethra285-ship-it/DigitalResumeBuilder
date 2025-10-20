package com.digitalresumebuilder.controller;

import com.digitalresumebuilder.model.Resume;
import com.digitalresumebuilder.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private ResumeService resumeService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("resumes", resumeService.getAllResumes());
        return "index";
    }

    @GetMapping("/add-resume")
    public String showAddResumeForm(Model model) {
        model.addAttribute("resume", new Resume());
        return "resumeForm";
    }
}
