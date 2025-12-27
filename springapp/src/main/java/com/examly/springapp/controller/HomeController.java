package com.examly.springapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "<h1>Welcome to Grievance Management System</h1>" +
               "<p>Application is running successfully!</p>" +
               "<h3>Available Endpoints:</h3>" +
               "<ul>" +
               "<li><a href='/api/departments'>View Departments</a></li>" +
               "<li><a href='/api/users'>View Users</a></li>" +
               "<li><a href='/api/grievances'>View Grievances</a></li>" +
               "<li><a href='/api/grievance-categories'>View Grievance Categories</a></li>" +
               "<li><a href='/api/comments'>View Comments</a></li>" +
               "</ul>";
    }

    @GetMapping("/health")
    @ResponseBody
    public String health() {
        return "Application is healthy and running!";
    }
}