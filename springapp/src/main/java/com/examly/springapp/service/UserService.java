package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.DepartmentRepository;
import com.examly.springapp.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public User saveUser(User user) {

        if (user.getDepartment() != null) {
            Long deptId = user.getDepartment().getDepartmentId();
            Department dept =
                departmentRepository.findById(deptId).orElse(null);
            user.setDepartment(dept);
        }

        return userRepository.save(user); 
    }
}



