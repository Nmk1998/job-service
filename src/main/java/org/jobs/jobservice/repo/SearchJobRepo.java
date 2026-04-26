package org.jobs.jobservice.repo;

import org.jobs.jobservice.model.SearchJobs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface SearchJobRepo extends JpaRepository<SearchJobs, Integer> {

    @Query("SELECT j FROM SearchJobs j WHERE " +
            "(LOWER(j.title) LIKE LOWER(CONCAT('%', :title, '%')) OR " +
            "LOWER(j.company) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
            "LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))")
    List<SearchJobs> searchByKeywordAndLocation(String title, String location);

    @Query("SELECT j FROM SearchJobs j WHERE " +
            "LOWER(j.title) LIKE LOWER(CONCAT('%', :title, '%')) OR " +
            "LOWER(j.company) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<SearchJobs> searchBykeyword(String title);

    @Query("SELECT DISTINCT j.title FROM SearchJobs j WHERE " +
            "LOWER(j.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<String> suggestTitles(String title);

    @Query("SELECT DISTINCT j.location FROM SearchJobs j WHERE " +
            "LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))")
    List<String> suggestLocation(String location);

    @Query("SELECT j.category, COUNT(j) FROM SearchJobs j GROUP BY j.category")
    List<Object[]> countCategoriesJob();

    @Query("SELECT j FROM SearchJobs j WHERE LOWER(j.category) = LOWER(:category)")
    List<SearchJobs> findByCategory(String category);

    @Query("SELECT j FROM SearchJobs j")
    List<SearchJobs> getListtOfJobs();
}
