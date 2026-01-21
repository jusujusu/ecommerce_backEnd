/*
* 사용자 정보 응답 dto
* */
package com.example.back.admin.dto.responseDTO;

import com.example.back.admin.entity.UserEntity;
import com.example.back.admin.entity.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
public class UserResponseDto {

    private Long id;
    private String email;
    private String nickname;
    private String name;
    private String phone;
    private String address;
    private String detailAddress;
    private UserRole role;


    // Entity를 DTO로 변환
    public static UserResponseDto of(UserEntity entity) {
        return UserResponseDto.builder()
                .id(entity.getId())
                .email(entity.getEmail())
                .nickname(entity.getNickname())
                .name(entity.getName())
                .phone(entity.getPhone())
                .address(entity.getAddress())
                .detailAddress(entity.getDetailAddress())
                .role(entity.getRole())
                .build();
    }
}
