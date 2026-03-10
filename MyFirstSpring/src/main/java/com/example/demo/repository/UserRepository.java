package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.UserEntity;

/**
* 1. 繼承 JpaRepository<Entity, ID_Type> 即可獲得 CRUD 與分頁功
能。
save()
findById()
findAll()
deleteById()
count()
existsById()

* 2. 繼承結構: JpaRepository -> PagingAndSortingRepository ->
CrudRepository 。
*/
@Repository // 雖然 Spring Data JPA 會自動識別繼承介面,但標上此註解是好習慣
public interface UserRepository extends JpaRepository<UserEntity,
Long> {
// 這裡目前不需要寫任何實作,findAll, save 等方法直接繼承而來
}
