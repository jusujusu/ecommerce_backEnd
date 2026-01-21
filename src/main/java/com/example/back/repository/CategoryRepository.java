package com.example.back.repository;

import com.example.back.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {

    // 최상위 카테고리(부모가 null인 것)들만 순서대로 조회
    @Query("SELECT c FROM CategoryEntity c WHERE c.parent IS NULL ORDER BY c.sortOrder ASC")
    List<CategoryEntity> findAllMainCategories();


}
