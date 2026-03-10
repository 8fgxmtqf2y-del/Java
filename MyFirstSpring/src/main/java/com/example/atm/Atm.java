package com.example.atm;

import jakarta.persistence.Entity; // JPA 的 @Entity 註解，用來告訴 Spring 這是一個資料庫實體
import jakarta.persistence.Id;     // JPA 的 @Id 註解，用來指定主鍵欄位
import jakarta.persistence.Table;  // JPA 的 @Table 註解，用來指定資料表名稱
import lombok.AllArgsConstructor;  // Lombok 註解，自動生成帶所有參數的建構子
import lombok.Data;               // Lombok 註解，自動生成 getter、setter、toString、equals、hashCode
import lombok.NoArgsConstructor;   // Lombok 註解，自動生成無參數建構子

@Entity // 標記這個類別對應資料庫中的一個表格
@Table(name = "atm") // 指定資料表名稱為 "atm"
@Data // Lombok 幫你生成所有欄位的 getter/setter、toString、hashCode、equals
@NoArgsConstructor // Lombok 幫你生成無參數建構子
@AllArgsConstructor // Lombok 幫你生成全參數建構子
public class Atm {

    @Id // 指定 account 欄位為資料表主鍵
    private String account; // 帳號欄位，長度可限制為 20，作為唯一識別

    private String password; // 密碼欄位，存的是加密後的亂碼 (BCrypt)

    private Integer balance; // 餘額欄位，整數型態
}
