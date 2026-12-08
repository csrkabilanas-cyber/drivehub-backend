package com.drivehub.drivehub.backend.controller;

import com.drivehub.drivehub.backend.entity.Application;
import com.drivehub.drivehub.backend.repository.ApplicationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationRepository applicationRepository;

    public ApplicationController(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    @GetMapping
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    @GetMapping("/student/{studentId}")
    public List<Application> getByStudent(@PathVariable Long studentId) {
        return applicationRepository.findByStudentId(studentId);
    }

    @PostMapping("/apply")
    public ResponseEntity<?> apply(@RequestBody Application request) {
        if (request.getStudentId() == null || request.getDriveId() == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "studentId and driveId are required"));
        }
        if (applicationRepository.findByStudentIdAndDriveId(request.getStudentId(), request.getDriveId()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "Already applied to this drive"));
        }
        request.setId(null);
        if (request.getStatus() == null || request.getStatus().isBlank()) {
            request.setStatus("APPLIED");
        }
        return ResponseEntity.ok(applicationRepository.save(request));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String newStatus = body.get("status");
        if (newStatus == null || newStatus.isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("message", "status is required"));
        }
        return applicationRepository.findById(id)
                .map(app -> {
                    app.setStatus(newStatus.trim().toUpperCase());
                    return ResponseEntity.ok(applicationRepository.save(app));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}