package com.example.atm;

public enum RspCode {
	SUCCESS(200, "操作成功"), PARAM_ERROR(400, "參數錯誤"), ACCOUNT_NOT_FOUND(404, "帳號不存在"), PASSWORD_ERROR(401, "密碼錯誤"),
	INSUFFICIENT_BALANCE(400, "餘額不足"), DUPLICATE_ACCOUNT(409, "帳號已存在");

	private int code;
	private String message;

RspCode(int code,String message){
	this.code = code;
	this.message = message;
}

	public int getCode() {
		return code;
	}

	public String getMessage() {
		return message;
	}
}
