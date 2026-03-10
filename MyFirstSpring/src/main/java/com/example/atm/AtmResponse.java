package com.example.atm;

import lombok.Data;

@Data
public class AtmResponse {
	private int code;
	private String message;
	private Atm data; // 回傳的帳戶資訊
	
	public AtmResponse(RspCode rspCode,Atm data) {
		this.code = rspCode.getCode();
		this.message = rspCode.getMessage();
		this.data = data;
		// 題目要求:Response 珠可以有 password 欄位,但不能有值(資安考量)
		if (this.data != null) {
			this.data.setPassword(null);
		}
	}
}
