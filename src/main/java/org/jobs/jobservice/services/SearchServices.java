package org.jobs.jobservice.services;

import org.jobs.jobservice.model.SearchJobs;
import org.jobs.jobservice.repo.SearchJobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class SearchServices {


    @Autowired
    private SearchJobRepo searchJobRepo;

    public List<SearchJobs> searchJobs(String title, String location) {
        if(title != null && !title.isEmpty() && location != null && !location.isEmpty()){
            return searchJobRepo.searchByKeywordAndLocation(title, location);
        }else if(title != null && !title.isEmpty()){
            return searchJobRepo.searchBykeyword(title);
        }

        return searchJobRepo.findAll();
    }
    public List<String> suggestTitles(String title) {

        return searchJobRepo.suggestTitles(title);
    }

    public List<String> suggestLocations(String location) {
        return searchJobRepo.suggestLocation(location);
    }

    public String postJob(SearchJobs searchJobs) {

        if(searchJobs.getTitle() == null || searchJobs.getTitle().isEmpty()){
            return "Title is required";
        }
        if(searchJobs.getLocation() == null || searchJobs.getLocation().isEmpty()){
            return "Location is required";
        }
        if(searchJobs.getJobType() == null || searchJobs.getJobType().isEmpty()){
            return "Job type is required";
        }
        if(searchJobs.getSalary() == null || searchJobs.getSalary().isEmpty()){
            return "Salary is required";
        }
        if(searchJobs.getCategory() == null || searchJobs.getCategory().isEmpty()){
            return "Category is required";
        }
        if(searchJobs.getCompany() == null || searchJobs.getCompany().isEmpty()){
            return "Company is required";
        }

        searchJobRepo.save(searchJobs);

        return "Job registered successfully";
    }


    public List<SearchJobs> getAllUsers() {
        List<SearchJobs> searchJobs = searchJobRepo.findAll();
        return searchJobs;
    }

    public Map<String, Long> countCategoriesJob() {
        List<Object[]> results = searchJobRepo.countCategoriesJob();
        Map<String, Long> counts = new HashMap<>();
        for (Object[] row : results) {
            counts.put((String) row[0], (Long) row[1]);
        }
        return counts;
    }

    public List<SearchJobs> getByCategory(String category) {

        return searchJobRepo.findByCategory(category);
    }

    public List<SearchJobs> getListtOfJobs() {
        return searchJobRepo.getListtOfJobs();
    }
}

