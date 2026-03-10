package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.demo.entity.Survey;

public interface SurveyRepository extends JpaRepository<Survey, Long> {

    @Query("""
        SELECT s FROM Survey s
        WHERE (:title IS NULL OR s.title LIKE %:title%)
          AND (:startDate IS NULL OR s.startDate >= :startDate)
          AND (:endDate IS NULL OR s.endDate <= :endDate)
        """)
    List<Survey> findByFilters(@Param("title") String title,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate);

    @Query("""
        SELECT s FROM Survey s
        WHERE s.status = 'PUBLISHED'
        AND s.startDate <= :today
        AND s.endDate >= :today
        """)
    List<Survey> findActiveSurveys(@Param("today") LocalDate today);

    // 補上這個新方法
    @Query("""
    	    SELECT s FROM Survey s
    	    WHERE s.status = 'PUBLISHED'
    	    AND (:title IS NULL OR s.title LIKE %:title%)
    	    AND (:startDate IS NULL OR s.startDate >= :startDate)
    	    AND (:endDate IS NULL OR s.endDate <= :endDate)
    	    """)
    	List<Survey> findActiveByFilters(
    	    @Param("title") String title,
    	    @Param("startDate") LocalDate startDate,
    	    @Param("endDate") LocalDate endDate);
}