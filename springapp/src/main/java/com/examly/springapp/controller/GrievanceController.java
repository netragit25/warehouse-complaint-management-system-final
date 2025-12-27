package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {
    
    @Autowired
    private GrievanceService grievanceService;
    
    @PostMapping
    public ResponseEntity<Grievance> create(@RequestBody Grievance grievance) {
        if (grievance == null) return ResponseEntity.badRequest().build();
        Grievance created = grievanceService.createGrievance(grievance);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @GetMapping
    public ResponseEntity<List<Grievance>> getAll() {
        List<Grievance> grievances = grievanceService.getAllGrievances();
        return ResponseEntity.ok(grievances);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Grievance> getById(@PathVariable Long id) {
        Grievance grievance = grievanceService.getGrievanceById(id);
        if (grievance == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(grievance);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Grievance> update(@PathVariable Long id, @RequestBody Grievance grievance) {
        Grievance updated = grievanceService.updateGrievance(id, grievance);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        grievanceService.deleteGrievance(id);
        return ResponseEntity.ok().build();
    }
}
