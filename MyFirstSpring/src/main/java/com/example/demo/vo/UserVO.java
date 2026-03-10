package com.example.demo.vo;


// VO: View Object 對應前端需求,負責資料格式化與展示優化
public record UserVO(
		String name,
		String contact,
		String statusText // 將 1/0 轉換為"啟用/停用"
		) {

}
