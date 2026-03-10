package com.example.demo.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
/**
* 這是 JPQL 的操作核心。
* JPQL 語法中的名詞,必須對應這裡的 "Class Name" 與 "Field Name"。
*/
@Entity
@Table(name = "person_info") // [教學重點]: 這是資料庫真實的表名 (Snake Case)
public class PersonInfo {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
// [教學重點]: JPQL 查詢時使用 "name",對應資料庫的 "user_name"
@Column(name = "user_name", nullable = false)
private String name;
private Integer age;
private LocalDate entryDate;
// Standard Getters, Setters, Constructor (省略以節省篇幅)
public PersonInfo() {}
public PersonInfo(String name, Integer age) {
this.name = name;
this.age = age;
}
public Long getId() {
    return id;
}

}
