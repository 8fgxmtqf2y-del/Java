package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
//Lombok 註解
//會自動幫你產生：
//getter、setter、toString、equals、hashCode
//所以一般情況下不用自己寫 getter / setter

public class OptionDTO {
	
	// 選項ID (更新時需要提供)
	private Long id; 
	

	// 選項顯示的文字
    // @NotBlank 表示不能是 null 或空字串
    // 這是資料驗證規則
	@NotBlank(message = "選項文字不能為空")
	private String optionText; // 選項文字
	
	// 選項排序用的數字
    // 例如：
    // 1 = 第一個選項
    // 2 = 第二個選項
	private int orderIndex;
	
	
}
