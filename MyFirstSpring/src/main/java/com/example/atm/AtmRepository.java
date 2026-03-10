package com.example.atm;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AtmRepository extends JpaRepository<Atm,String>{

	// 基本 CRUD 由 JPA 提供
}
