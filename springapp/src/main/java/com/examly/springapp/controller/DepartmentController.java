package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Department;
import com.examly.springapp.service.DepartmentService;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

  @Autowired
  private DepartmentService departmentService;


  @PostMapping
  public ResponseEntity<Department> createDepartment(
      @RequestBody Department department) {

    Department saved = departmentService.saveDepartment(department);
    return new ResponseEntity<>(saved, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Department>> getAllDepartments() {
    return ResponseEntity.ok(departmentService.getAllDepartments());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Department> getDepartmentById(
      @PathVariable long id) {

    return ResponseEntity.ok(departmentService.getDepartmentById(id));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Department> updateDepartment(
      @PathVariable long id,
      @RequestBody Department department) {

    return ResponseEntity.ok(
        departmentService.updateDepartment(id, department)
    );
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Object> deleteDepartment(
      @PathVariable long id) {

    departmentService.deleteDepartment(id);
    return ResponseEntity.ok().build();
  }

  @GetMapping("/page/{pageNumber}/{pageSize}")
  public ResponseEntity<Page<Department>> getDepartmentsWithPagination(
      @PathVariable int pageNumber,
      @PathVariable int pageSize) {

    Page<Department> page =
        departmentService.getDepartmentsWithPagination(pageNumber, pageSize);

    return ResponseEntity.ok(page);
  }
}

