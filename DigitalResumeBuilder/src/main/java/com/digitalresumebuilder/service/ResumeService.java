package com.digitalresumebuilder.service;

import com.digitalresumebuilder.model.Resume;
import com.digitalresumebuilder.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    public Resume saveResume(Resume resume) {
        return resumeRepository.save(resume);
    }

    public List<Resume> getAllResumes() {
        return resumeRepository.findAll();
    }

    public Resume getResumeById(Long id) {
        Optional<Resume> opt = resumeRepository.findById(id);
        return opt.orElse(null);
    }

    public void deleteResume(Long id) {
        resumeRepository.deleteById(id);
    }
}
