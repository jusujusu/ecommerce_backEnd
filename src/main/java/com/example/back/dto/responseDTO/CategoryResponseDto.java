package com.example.back.dto.responseDTO;

import com.example.back.entity.CategoryEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryResponseDto {

    private Long id;
    private String name;
    private int sortOrder;
    private List<CategoryResponseDto> children;

    // Entity를 DTO로 변환
    public static CategoryResponseDto of(CategoryEntity entity) {
        return CategoryResponseDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .sortOrder(entity.getSortOrder())
                .children(entity.getChildren().stream()
                        .map(CategoryResponseDto::of)
                        .toList())
                .build();
    }
}
