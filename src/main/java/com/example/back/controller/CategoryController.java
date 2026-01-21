package com.example.back.controller;

import com.example.back.dto.requestDTO.CategoryRequestDto;
import com.example.back.dto.responseDTO.CategoryResponseDto;
import com.example.back.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    // 카테고리 등록
    @PostMapping
    public ResponseEntity<Long> create(@RequestBody CategoryRequestDto requestDto) {
        return ResponseEntity.ok(categoryService.saveCategory(requestDto));
    }

    // 트리 구조 전체 조회
    @GetMapping
    public ResponseEntity<List<CategoryResponseDto>> getAllTree() {
        return ResponseEntity.ok(categoryService.findAllTree());
    }

    // 카테고리 수정
    @PatchMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Long id,
            @RequestBody CategoryRequestDto requestDto) {
        categoryService.updateCategory(id, requestDto);
        return ResponseEntity.ok().build();

    }

    // 카테고리 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok().build();
    }

}
