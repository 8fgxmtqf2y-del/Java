package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Questionnaire;
import com.example.demo.repository.QuestionnaireDao;

@Service
public class QuestionnaireService {
	
	private QuestionnaireDao questionnaireDao;
	
	public Questionnaire createQuestionnair(Questionnaire q) {
		return questionnaireDao.save(q);
	}
}
