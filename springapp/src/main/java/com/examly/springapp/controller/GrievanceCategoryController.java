package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService categoryService;

    @PostMapping
    public ResponseEntity<GrievanceCategory> createCategory(@RequestBody GrievanceCategory category) {
        GrievanceCategory created = categoryService.createCategory(category);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllCategories() {
        List<GrievanceCategory> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getCategoryById(@PathVariable Long id) {
        GrievanceCategory category = categoryService.getCategoryById(id);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(category);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateCategory(@PathVariable Long id, @RequestBody GrievanceCategory category) {
        GrievanceCategory updated = categoryService.updateCategory(id, category);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/search/{query}")
    public ResponseEntity<List<GrievanceCategory>> searchCategories(@PathVariable String query) {
        List<GrievanceCategory> result = categoryService.searchCategories(query);
        return ResponseEntity.ok(result);
    }
}

