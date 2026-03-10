package com.example.demo.entity;

import jakarta.persistence.*; // Spring Boot 3 必須使用 jakarta.*,而非 javax.*
import lombok.Data;

/**
 * @Entity 標示這是一個與資料庫映射的類別
 */
@Entity
@Table(name = "users") // 指定資料庫中的 Table 名稱
@Data
public class UserEntity {
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	@Id // 對應 Primary Key
	// @GeneratedValue -> 主鍵的值由系統自動產生
	// strategy = GenerationType.IDENTITY -> 使用資料庫的自動遞增機制
	@GeneratedValue(strategy = GenerationType.IDENTITY) // 對應 Auto Increment
	private Long id;
	@Column(nullable = false, length = 50)
	private String name;
	private String password; // 敏感資料
	private String email;
	private Integer status; // 1:啟用, 0:停用

	// JPA 規範要求必須有無參數建構子 (No-Args Constructor)
	public UserEntity() {
	}

	// 為了方便演示用的建構子
	public UserEntity(String name, String email) {
		this.name = name;
		this.email = email;
	}

	// Getters and Setters
	// toString() (建議覆寫以方便 Log 觀察)
	@Override
	public String toString() {
		return "User{id=" + id + ", name='" + name + "'}";
	}
	
	
}
