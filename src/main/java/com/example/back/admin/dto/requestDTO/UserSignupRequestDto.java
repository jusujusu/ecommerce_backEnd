/*
* 회원 가입 시 필요한 정보 dto
* */
package com.example.back.admin.dto.requestDTO;

import com.example.back.admin.entity.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserSignupRequestDto {

    private String email;
    private String password;
    private String nickname;
    private String name;
    private String phone;
    private String address;
    private String detailAddress;
    private UserRole role;

}
