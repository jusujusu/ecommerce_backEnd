/*
상품 카테고리 엔티티
* */

package com.example.back.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "category")
@Getter
@ToString(exclude = {"parent", "children"})
@NoArgsConstructor
public class CategoryEntity {

    // id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 카테고리 이름
    @Column(nullable = false)
    private String name;

    // 부모 카테고리 (self join)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private CategoryEntity parent;

    // 자식 카테고리들
    @OneToMany(
            mappedBy = "parent",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<CategoryEntity> children = new ArrayList<>();

    // 정렬 순서
    private int sortOrder;


    @Builder
    public CategoryEntity(
            String name,
            CategoryEntity parent,
            int sortOrder
    ) {
        this.name = name;
        this.parent = parent;
        this.sortOrder = sortOrder;
    }

    // 연관관계 편의 메서드
    public void addChildCategory(CategoryEntity child) {
        this.children.add(child);
        child.assignParent(this);
    }

    // 내부에서만 사용하는 부모 설정 메서드
    public void assignParent(CategoryEntity parent) {
        this.parent = parent;
    }


    // ---------- 비즈니스 로직 ----------

    // 수정
    public void update(String name, int sortOrder) {
        this.name = name;
        this.sortOrder = sortOrder;
    }

}
