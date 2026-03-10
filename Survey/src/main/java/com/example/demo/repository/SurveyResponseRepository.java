package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.SurveyResponse;




/**
 * SurveyResponseRepository
 * 
 * 負責操作問卷填寫紀錄 (SurveyResponse) 的資料庫層。
 * 繼承 JpaRepository 後，會自動擁有基本 CRUD 功能：
 *  - save()
 *  - findById()
 *  - findAll()
 *  - deleteById()
 */
public interface SurveyResponseRepository extends JpaRepository<SurveyResponse, Long>{
	
	/**
     * 檢查某個 email 是否已經填寫過指定問卷
     *
     * Spring Data JPA 會根據方法名稱自動產生 SQL：
     * 
     * select count(*) 
     * from survey_response 
     * where survey_id = ? and email = ?
     *
     * @param surveyId 問卷 ID
     * @param email 填寫者 Email
     * @return true = 已填寫過
     *         false = 尚未填寫
     */
	boolean existsBySurveyIdAndEmail(Long surveyId, String
			email);
	
	List<SurveyResponse> findBySurveyId(Long surveyId);
	
	List<SurveyResponse> findBySurveyIdOrderByIdDesc(Long surveyId);
	
	
}
