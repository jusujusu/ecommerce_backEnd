package com.example.back.admin.entity;

import com.example.back.entity.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserEntity extends BaseTimeEntity {

    // id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 이메일
    @Column(unique = true, nullable = false)
    private String email;

    // 비밀번호
    @Column(nullable = false)
    private String password;

    // 닉네임
    @Column(nullable = false)
    private String nickname;

    // 이름
    @Column(nullable = false)
    private String name;

    // 전화 번호
    @Column(nullable = false)
    private String phone;

    // 주소
    @Column(nullable = false)
    private String address;

    // 상세 주소
    @Column(nullable = false)
    private String detailAddress;

    // 권한
    @Enumerated(EnumType.STRING) // db에 "ADMIN", "USER" 문자열로 저장
    @Column(nullable = false)
    private UserRole role;

    @Builder
    public UserEntity(
            String email,
            String password,
            String nickname,
            String name,
            String phone,
            String address,
            String detailAddress,
            UserRole role
    ) {
        this.email = email;
        this.password = password;
        this.nickname = nickname;
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.detailAddress = detailAddress;
        this.role = role != null ? role : UserRole.USER; // 기본값 USER
    }

    // ---------- 비즈니스 로직 ----------

    // 내 정보 수정
    public void updateProfile(String nickname, String phone, String address, String detailAddress) {
        this.nickname = nickname;
        this.phone = phone;
        this.address = address;
        this.detailAddress = detailAddress;
    }

    // 비밀번호 변경
    public void updatePassword(String newPassword) {
        this.password = newPassword;
    }


}
