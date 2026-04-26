package org.jobs.jobservice.controller;

import org.jobs.jobservice.model.SearchJobs;
import org.jobs.jobservice.services.SearchServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
public class JobPostController {

    @Autowired
    private SearchServices searchServices;

    @PostMapping("/postjob")
    public ResponseEntity<String> postJob(@RequestBody SearchJobs searchJobs) {
        try {
            searchServices.postJob(searchJobs);
            return ResponseEntity.status(201).body("Job posted successfully");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }
}