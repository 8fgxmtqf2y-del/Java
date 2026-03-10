package com.example.demo.dto;

import java.util.List;
import lombok.Data;

@Data
public class ConfirmViewDTO {
    private Long surveyId;
    private String name;
    private String phone;
    private String email;
    private Integer age;
    private List<ConfirmQuestionDTO> questions;

    @Data
    public static class ConfirmQuestionDTO {
        private Long questionId;
        private String questionTitle;
        private String type;
        private String answer; // 答案文字（已轉換好）
    }
}