/*
* 정보 수정시 필요한 정보 dto
* */
package com.example.back.admin.dto.requestDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserUpdateDto {

    private String nickname;
    private String phone;
    private String address;
    private String detailAddress;

}
