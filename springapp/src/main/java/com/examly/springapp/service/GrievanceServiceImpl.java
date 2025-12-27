package com.examly.springapp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;

@Service
public class GrievanceServiceImpl implements GrievanceService {

    @Autowired
    private GrievanceRepository grievanceRepository;

    @Override
    public Grievance createGrievance(Grievance grievance) {
        grievance.setCreatedAt(LocalDateTime.now());
        grievance.setUpdatedAt(LocalDateTime.now());
        return grievanceRepository.save(grievance);
    }

    @Override
    public List<Grievance> getAllGrievances() {
        return grievanceRepository.findAll();
    }

    @Override
    public Grievance getGrievanceById(Long id) {
        Optional<Grievance> grievance = grievanceRepository.findById(id);
        return grievance.orElse(null);
    }

    @Override
    public Grievance updateGrievance(Long id, Grievance grievance) {
        Optional<Grievance> existingGrievance = grievanceRepository.findById(id);
        if (existingGrievance.isPresent()) {
            Grievance updated = existingGrievance.get();
            updated.setTitle(grievance.getTitle());
            updated.setDescription(grievance.getDescription());
            updated.setPriority(grievance.getPriority());
            updated.setStatus(grievance.getStatus());
            updated.setUpdatedAt(LocalDateTime.now());
            updated.setGrievanceCategory(grievance.getGrievanceCategory());
            return grievanceRepository.save(updated);
        }
        return null;
    }

    @Override
    public void deleteGrievance(Long id) {
        grievanceRepository.deleteById(id);
    }
}
