package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository categoryRepository;

    @Override
    public GrievanceCategory createCategory(GrievanceCategory category) {
        return categoryRepository.save(category);
    }

    @Override
    public List<GrievanceCategory> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public GrievanceCategory getCategoryById(Long id) {
        Optional<GrievanceCategory> category = categoryRepository.findById(id);
        return category.orElse(null);
    }

    @Override
    public GrievanceCategory updateCategory(Long id, GrievanceCategory category) {
        Optional<GrievanceCategory> existingCategory = categoryRepository.findById(id);
        if (existingCategory.isPresent()) {
            GrievanceCategory updated = existingCategory.get();
            updated.setCategoryName(category.getCategoryName());
            updated.setDescription(category.getDescription());
            updated.setDepartment(category.getDepartment());
            return categoryRepository.save(updated);
        }
        return null;
    }

    @Override
    public List<GrievanceCategory> searchCategories(String query) {
        return categoryRepository.findByCategoryNameContainingIgnoreCase(query);
    }
}
