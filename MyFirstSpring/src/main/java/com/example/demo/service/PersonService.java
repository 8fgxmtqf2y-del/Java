package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import com.example.demo.entity.PersonInfo;
import com.example.demo.repository.PersonInfoRepository;

import jakarta.transaction.Transactional;

@Service
public class PersonService {

	private final CommandLineRunner demoCrud;

	private final PersonInfoRepository repository;

	public PersonService(PersonInfoRepository repository, CommandLineRunner demoCrud) {
		this.repository = repository;
		this.demoCrud = demoCrud;
	}

	public void insertRawData() {
		// --- 測試 INSERT (Native SQL) ---
		System.out.println(" 執行原生 INSERT...");
		repository.insertRawData("測試人員A", 25, LocalDate.now());
		repository.insertRawData("測試人員B", 40, LocalDate.now());
	}

	public void findByAgeGreaterThan() {

		// --- 測試模式一:JPQL ---
		System.out.println(" 測試 JPQL (Age >= 30)...");
		List<PersonInfo> jpqlResults = repository.findByAgeGreaterThanJpql(30);
		System.out.println("JPQL 結果筆數: " + jpqlResults.size());

		// --- 測試模式二:Native SQL ---
		System.out.println(" 測試 Native SQL (Age >= 30)...");
		List<PersonInfo> nativeResults = repository.findByAgeGreaterThanNative(30);
		System.out.println("Native SQL 結果筆數: " + nativeResults.size());
	}

	@Transactional
	public void updateNameById() {
//		為了後續測試，我們先抓出資料庫中的一筆資料來取得ID
		PersonInfo sample = repository.findAll().stream().findFirst().orElse(null);

		if (sample != null) {
			Long targetId = sample.getId();
//			--- 測試UPDATE (@Modifying) ---
			System.out.println("\n[2] 執行UPDATE(ID:" + targetId + ")...");
			int updateRows = repository.updateNameById(targetId, "新名字");
			System.out.println("更新行數:" + updateRows);

		}
	}

	/**
	 * 演示緩存陷阱 (Live Demo)
	 */
	@Transactional // [必要]: DML 操作需要事務
	public void demoCacheTrap(String name) {
		// 1. 先查詢 (JPA 把資料快取到 Level 1 Cache)
		PersonInfo person = repository.findByNameNative(name).get(0);
		System.out.println("查詢 1 (Before): " + person);
		// 2. 執行 Update (直接打 DB,但 JPA Cache 不知道)
		// 呼叫 updateCityLegacy (沒有 clearAutomatically)
		repository.updateAgeLegacy(name, 88);
		// 3. 同一個事務內再次查詢
		// [觀察點]: 這裡會直接從 Cache 拿舊資料,而不會去 DB 查
		PersonInfo personAgain = repository.findByNameNative(name).get(0);
		System.out.println("查詢 2 (After Legacy Update): " + personAgain);
	}

	/**
	 * 演示緩存清理 (Live Demo)
	 */
	@Transactional // [必要]: DML 操作需要事務
	public void demoCacheClean(String name) {
		// 1. 先查詢 (JPA 把資料快取到 Level 1 Cache)
		PersonInfo person = repository.findByNameNative(name).get(0);
		System.out.println("查詢 1 (Before): " + person);
		// 2. 執行 Update (直接打 DB,但 JPA Cache 不知道)
		// 呼叫 updateCityLegacy (沒有 clearAutomatically)
		repository.updateAgeCorrectly(name, 88);
		// 3. 同一個事務內再次查詢
		// [觀察點]: 這裡會直接從 Cache 拿舊資料,而不會去 DB 查
		PersonInfo personAgain = repository.findByNameNative(name).get(0);
		System.out.println("查詢 2 (After Legacy Update): " + personAgain);
	}
}
