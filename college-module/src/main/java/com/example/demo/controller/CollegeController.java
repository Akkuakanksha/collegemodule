package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.College;
import com.example.demo.service.CollegeService;

@RestController // Marks this as a doorway for web requests
@RequestMapping("/api/colleges") // The base URL for this module
@CrossOrigin(origins = "http://localhost:3000") // Allows your React app to talk to it
public class CollegeController {

    @Autowired
    private CollegeService service;

    // 1. URL to add a college: POST http://localhost:8080/api/colleges/add[cite: 1, 2]
    @PostMapping("/add")
    public College addCollege(@RequestBody College college) {
        return service.addCollege(college);
    }

    // 2. URL to get all colleges: GET http://localhost:8080/api/colleges/getall[cite: 1, 2]
    @GetMapping("/getall")
    public List<College> getAll() {
        return service.getAllColleges();
    }

    // 3. URL to find one college: GET http://localhost:8080/api/colleges/get/{id}[cite: 2]
    @GetMapping("/get/{id}")
    public College getById(@PathVariable long id) {
        return service.searchCollege(id);
    }

    // 4. URL to delete: DELETE http://localhost:8080/api/colleges/delete/{id}[cite: 1, 2]
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id) {
        service.deleteCollege(id);
    }

    // 5. URL to update: PUT http://localhost:8080/api/colleges/update[cite: 1, 2]
    @PutMapping("/update")
    public College update(@RequestBody College college) {
        return service.updateCollege(college);
    }
}