package com.example.demo.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.SurveyDTO;
import com.example.demo.service.SurveyService;
import com.example.demo.vo.AppResponse;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

//告訴 Spring：這是一個「控制器」，專門處理 HTTP 請求
//回傳的資料會自動轉成 JSON 格式
@RestController

//允許 Angular (4200) 來呼叫這個 API
//不加這個會出現 CORS 錯誤
@CrossOrigin(origins = "http://localhost:4200",allowCredentials = "true")

//設定這個 Controller 的共用網址開頭
@RequestMapping("/api/admin/surveys")

public class AdminSurveyController {

	@Autowired
	// 自動注入 SurveyService
	// 等於告訴 Spring：幫我準備好這個物件
	private SurveyService surveyService;

	// 以下兩個是 getter / setter
	// 通常不是必要，但有時測試會用到
	public SurveyService getSurveyService() {
		return surveyService;
	}

	public void setSurveyService(SurveyService surveyService) {
		this.surveyService = surveyService;
	}

	/**
	 * --------------------------------------------------- 新增問卷
	 */

	// 使用 POST 方法
	// URL: /api/admin/surveys
	@PostMapping

	// @RequestBody 表示前端傳來的 JSON 會轉成 SurveyDTO
	// @Valid 表示會檢查 DTO 裡的驗證規則
	public AppResponse<?> createSurvey(@RequestBody @Valid SurveyDTO surveyDTO) {
		// 呼叫 Service 去儲存資料
		return surveyService.saveSurvey(surveyDTO);
	}

	/**
	 * -------------------------------------------------------------------- 更新問卷
	 */

	// URL: /api/admin/surveys/1
	// {id} 是路徑參數
	@PostMapping("/{id}")
	// 把網址上的 id 設定進 DTO
	// 這樣 Service 才知道是「更新」不是新增
	public AppResponse<?> updateSurvey(@PathVariable("id") Long id, @RequestBody @Valid SurveyDTO surveyDTO) {
		surveyDTO.setId(id); // 確保 DTO 中包含 ID 以便更新
		return surveyService.saveSurvey(surveyDTO);
	}

	/**
	 * ----------------------------------------------------- 查詢問卷 (可帶篩選條件)
	 */

	// 使用 GET 方法
	// URL: /api/admin/surveys?title=xxx&startDate=2024-01-01
	@GetMapping
	// 取得網址上的 title 參數
	// required = false 表示可以不傳
	public AppResponse<?> getSurveys(@RequestParam(name = "title", required = false) String title,

			// 把字串轉成 LocalDate
			@RequestParam(name = "startDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
			@RequestParam(name = "endDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
		// 將篩選條件傳交給 Service 處理業務查詢
		return surveyService.getSurveysByAdmin(title, startDate, endDate);
	}

	/**
	 * [功能] 刪除問卷
	 * -------------------------------------------------------------------------
	 * 【技術細節】 1. @DeleteMapping: 指定使用 DELETE 方法。
	 */
	// 使用 DELETE 方法
	// URL: /api/admin/surveys/1
	@DeleteMapping("/{id}")
	public AppResponse<?> deleteSurvey(@PathVariable("id") Long id) {
		// 根據 id 刪除資料
		return surveyService.deleteSurvey(id);
	}

	/**
	 * ------------------------------------------------------------------------
	 * 查詢單一問卷
	 */
	@GetMapping("/{id}")
	// URL: /api/admin/surveys/1
	public AppResponse<?> getSurveyById(@PathVariable("id") Long id) {
		// 根據 id 取得詳細資料
		return surveyService.getSurveyDetails(id);
	}

	/**
	 * [功能] 取得該問卷的所有填寫者清單
	 */
	@GetMapping("/{id}/responses")
	public AppResponse<?> getSurveyResponses(@PathVariable("id") Long id) {
		return surveyService.getSurveyResponses(id);
	}

	/**
	 * [功能] 取得單一作答詳細內容 [路徑] /api/admin/surveys/response-detail/{responseId}
	 */
	@GetMapping("/response-detail/{responseId}")
	public AppResponse<?> getResponseDetail(@PathVariable("responseId") Long responseId) {
		return surveyService.getResponseDetail(responseId);
	}

	@GetMapping("/{id}/stats")
	public AppResponse<?> getSurveyStats(@PathVariable("id") Long id) {
		return surveyService.getSurveyStats(id);
	}

	/**
	 * [功能] 1. 編輯問卷暫存至 Session
	 */
	@PostMapping("/session-store")
	public AppResponse<?> storeSurveyInSession(@RequestBody SurveyDTO surveyDTO, HttpSession session) {
		return surveyService.saveAdminSurveyToSession(surveyDTO, session);
	}

	/**
	 * [功能] 2. 從 Session 取得編輯中的問卷
	 */
	@GetMapping("/session-get")
	public AppResponse<?> getSurveyFromSession(HttpSession session) {
		return surveyService.getAdminSurveyFromSession(session);
	}

	/**
	 * [功能] 3. 確認提交問卷並決定是否發佈
	 */
	@PostMapping("/confirm-commit")
	public AppResponse<?> confirmSurveyCommit(@RequestParam(name = "isPublish") boolean isPublish,
			HttpSession session) {
		return surveyService.commitAdminSurveyFromSession(isPublish, session);
	}
}
