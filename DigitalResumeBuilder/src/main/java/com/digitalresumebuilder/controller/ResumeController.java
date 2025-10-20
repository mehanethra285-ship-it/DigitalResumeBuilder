package com.digitalresumebuilder.controller;

import com.digitalresumebuilder.model.Resume;
import com.digitalresumebuilder.service.ResumeService;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;

@Controller
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @PostMapping("/save-resume")
    public String saveResume(@ModelAttribute Resume resume) {
        resumeService.saveResume(resume);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editResume(@PathVariable Long id, Model model) {
        Resume resume = resumeService.getResumeById(id);
        model.addAttribute("resume", resume);
        return "resumeForm";
    }

    @GetMapping("/delete/{id}")
    public String deleteResume(@PathVariable Long id) {
        resumeService.deleteResume(id);
        return "redirect:/";
    }

    @GetMapping("/view/{id}")
    public String viewResume(@PathVariable Long id, Model model) {
        Resume resume = resumeService.getResumeById(id);
        model.addAttribute("resume", resume);
        return "preview";
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> downloadResume(@PathVariable Long id) {
        Resume resume = resumeService.getResumeById(id);
        if (resume == null) return ResponseEntity.notFound().build();

        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document, out);
            document.open();

            document.add(new Paragraph("Digital Resume"));
            document.add(new Paragraph("--------------------------------------------------"));
            document.add(new Paragraph("Name: " + safe(resume.getName())));
            document.add(new Paragraph("Email: " + safe(resume.getEmail())));
            document.add(new Paragraph("Phone: " + safe(resume.getPhone())));
            document.add(new Paragraph("Address: " + safe(resume.getAddress())));
            document.add(new Paragraph("Education: " + safe(resume.getEducation())));
            document.add(new Paragraph("Skills: " + safe(resume.getSkills())));
            document.add(new Paragraph("Experience: " + safe(resume.getExperience())));
            document.add(new Paragraph("Projects: " + safe(resume.getProjects())));
            document.add(new Paragraph("Languages Known: " + safe(resume.getLanguages())));
            document.add(new Paragraph("Profile Summary: " + safe(resume.getSummary())));

            document.close();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", (resume.getName() != null ? resume.getName() : "resume") + "_Resume.pdf");

            return ResponseEntity.ok().headers(headers).body(out.toByteArray());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    // helper to avoid nulls in PDF
    private String safe(String s) {
        return s == null ? "" : s;
    }
}
