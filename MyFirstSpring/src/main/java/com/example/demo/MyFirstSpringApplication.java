package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.demo.entity.UserEntity;
import com.example.demo.repository.UserRepository;

@SpringBootApplication
public class MyFirstSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyFirstSpringApplication.class, args);
	}

	@Bean
	public CommandLineRunner demoCrud(UserRepository repository) {
		return (args) -> {
			System.out.println("--- Slide 04: 內建 CRUD 演示 ---");

			// Create - save()
			// 若 ID 為 null 則執行 INSERT,若 ID 存在則執行 UPDATE
			var newUser = new UserEntity("Cathy", "cathy@test.com");
			repository.save(newUser);
			System.out.println(" 新增成功: " + newUser);

			// Read - count() & findAll()
			long count = repository.count();
			System.out.println(" 目前資料總筆數: " + count);

			repository.findAll().forEach(System.out::println);
		};
	}
}
