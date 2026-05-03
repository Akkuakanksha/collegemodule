package com.example.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entity.College;
import com.example.demo.repository.ICollegeRepository;

@Service // This tells Spring Boot that this class handles the business logic
public class CollegeService {

    @Autowired // This automatically connects our 'Librarian' (Repository) here
    private ICollegeRepository repository;

    // 1. Function to add a new college to the database[cite: 2]
    public College addCollege(College college) {
        return repository.save(college);
    }

    // 2. Function to get a list of all colleges[cite: 2]
    public List<College> getAllColleges() {
        return repository.findAll();
    }

    // 3. Function to find one specific college by its ID[cite: 2]
    public College searchCollege(long id) {
        return repository.findById(id).orElse(null);
    }

    // 4. Function to delete a college using its ID[cite: 2]
    public boolean deleteCollege(long id) {
        repository.deleteById(id);
        return true;
    }
    
    // 5. Function to update information of an existing college[cite: 2]
    public College updateCollege(College college) {
        return repository.save(college);
    }
}