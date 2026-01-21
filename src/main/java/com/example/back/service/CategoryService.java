package com.example.back.service;

import com.example.back.dto.requestDTO.CategoryRequestDto;
import com.example.back.dto.responseDTO.CategoryResponseDto;
import com.example.back.entity.CategoryEntity;
import com.example.back.repository.CategoryRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    // 카테고리 생성
    @Transactional
    public Long saveCategory(CategoryRequestDto dto) {

        CategoryEntity parent = null;

        // 부모 카테고리 없을 경우
        if (dto.getParentId() != null) {
            parent = categoryRepository.findById(dto.getParentId())
                    .orElseThrow(() -> new IllegalArgumentException("부모 카테고리가 없습니다."));
        }

        CategoryEntity category = CategoryEntity.builder()
                .name(dto.getName())
                .parent(parent)
                .sortOrder(dto.getSortOrder())
                .build();

        if (parent != null) {
            parent.addChildCategory(category);
        }

        return categoryRepository.save(category).getId();
    }

    // 전체 트리 구조 조회 (Hover 메뉴용)
    public List<CategoryResponseDto> findAllTree() {
        return categoryRepository.findAllMainCategories().stream()
                .map(CategoryResponseDto::of)
                .toList();
    }

    // 카테고리 수정
    @Transactional
    public void updateCategory(
            Long id,
            CategoryRequestDto dto
    ) {
        CategoryEntity category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("카테고리가 없습니다."));

        category.update(dto.getName(), dto.getSortOrder());

    }

    // 카테고리 삭제
    @Transactional
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

}
