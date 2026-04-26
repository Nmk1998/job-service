package org.jobs.jobservice.controller;

import org.jobs.jobservice.model.SearchJobs;
import org.jobs.jobservice.services.SearchServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jobs")
public class SearchController {

    @Autowired
    private SearchServices searchServices;

    @GetMapping("/search")
    public List<SearchJobs> searchJobs(@RequestParam String title, @RequestParam String location) {
        try{
            return searchServices.searchJobs(title, location);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    @GetMapping("/suggest/titles")
    public List<String> suggestTitles(@RequestParam String title) {
        return searchServices.suggestTitles(title);
    }

    @GetMapping("/suggest/locations")
    public List<String> suggestLocations(@RequestParam String location) {
        return searchServices.suggestLocations(location);
    }



    @GetMapping("/alljobs")
    public ResponseEntity<List<SearchJobs>>getAllJobs() {
        List<SearchJobs> jobs =  searchServices.getAllUsers();
        return new ResponseEntity<>(jobs, HttpStatus.OK);

    }

    @GetMapping("/category-card")
    public Map<String, Long> countCategoriesJob(){

        return searchServices.countCategoriesJob();

    }

    @GetMapping("/by-category")
    public List<SearchJobs> getByCategory(@RequestParam String category) {
        return searchServices.getByCategory(category);
    }

    @GetMapping("/jobs-list-from-db")
    public List<SearchJobs> getListtOfJobs() {
        return searchServices.getListtOfJobs();
    }

}
