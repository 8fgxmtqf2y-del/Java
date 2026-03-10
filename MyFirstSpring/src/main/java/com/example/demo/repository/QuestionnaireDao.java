package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Questionnaire;

@Repository 
public interface QuestionnaireDao extends JpaRepository<Questionnaire,Integer>{

}
