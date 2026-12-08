package com.drivehub.drivehub.backend.controller;

import com.drivehub.drivehub.backend.entity.PlacementDrive;
import com.drivehub.drivehub.backend.repository.PlacementDriveRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drives")
public class PlacementDriveController {

    private final PlacementDriveRepository driveRepository;

    public PlacementDriveController(PlacementDriveRepository driveRepository) {
        this.driveRepository = driveRepository;
    }

    @GetMapping
    public List<PlacementDrive> getAllDrives() {
        return driveRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<PlacementDrive> createDrive(@RequestBody PlacementDrive drive) {
        PlacementDrive saved = driveRepository.save(drive);
        return ResponseEntity.ok(saved);
    }
}