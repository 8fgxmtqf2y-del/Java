package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.PersonInfo;

@Repository
public interface PersonInfoRepository extends JpaRepository<PersonInfo, Long> {
	// --- 模式一:JPQL (預設模式) ---
	// nativeQuery = false (預設值,可省略)
	@Query("SELECT p FROM PersonInfo p WHERE p.age >= ?1")
	List<PersonInfo> findByAgeGreaterThanJpql(Integer age);

	// --- 模式二:Native SQL (原生模式) ---
	// 必須開啟 nativeQuery = true
	@Query(value = "SELECT * FROM person_info WHERE age>=?1", nativeQuery = true)

	List<PersonInfo> findByAgeGreaterThanNative(Integer age);

	// --- 寫入規範:UPDATE / DELETE —
	// [規範 1]: 必須加上 @Modifying 通知 JPA 這不是查詢
	// [規範 2]: 返回值可以是 void 或 int (受影響行數)
	@Modifying
	@Query("UPDATE PersonInfo p SET p.name = :newName WHERE p.id = :id")
	int updateNameById(@Param("id") Long id, @Param("newName") String newName);

	// --- 寫入規範:INSERT (特殊限制) ---
	// [規範 3]: JPQL 不支援 INSERT INTO Entity,必須用 Native Query [cite: 76]
	@Modifying
	@Query(value = "INSERT INTO person_info (user_name, age,entry_date) VALUES (:name, :age, :date)", nativeQuery = true)
	void insertRawData(@Param("name") String name, @Param("age") Integer age, @Param("date") LocalDate date);

	@Query(value = "SELECT * FROM person_info WHERE user_name = ?1", nativeQuery = true)
	List<PersonInfo> findByNameNative(String name);

	// [陷阱題]: 只加 @Modifying,不清除緩存
	@Modifying

	@Query("UPDATE PersonInfo p SET p.age = :newAge WHERE p.name = :name")
	int updateAgeLegacy(@Param("name") String name, @Param("newAge") int age);

	// [標準答案]: 加上 clearAutomatically = true
	// [AI 說明]: 執行後強制清空 Level 1 Cache (Persistence Context)
	// 確保下一次查詢會重新從資料庫撈取最新數據
	@Modifying(clearAutomatically = true)

	@Query("UPDATE PersonInfo p SET p.age = :newAge WHERE p.name = :name")
	int updateAgeCorrectly(@Param("name") String name, @Param("newAge") int age);
}
