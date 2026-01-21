package com.example.back.admin.controller;

import com.example.back.admin.dto.requestDTO.UserSignupRequestDto;
import com.example.back.admin.dto.requestDTO.UserUpdateDto;
import com.example.back.admin.dto.responseDTO.UserResponseDto;
import com.example.back.admin.service.UserService;
import com.example.back.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 회원 가입
    @PostMapping("/signup")
    public ResponseEntity<Long> signup(@RequestBody UserSignupRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.signup(dto));
    }

    /*
    // 회원 정보 조회
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getInfo(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUser(id));
    }

    // 회원 정보 수정
    @PatchMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Long id,
            @RequestBody UserUpdateDto dto) {
        userService.updateMyInfo(id, dto);
        return ResponseEntity.ok().build();
    }
    */

    // 로그인한 회원 정보 조회
    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> getInfo(@AuthenticationPrincipal CustomUserDetails userDetails) {

        return ResponseEntity.ok(userService.getUserByEmail(userDetails.getUsername()));
    }

    // 로그인한 회원 정보 수정
    @PatchMapping("/modify")
    public ResponseEntity<UserResponseDto> update(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody UserUpdateDto dto)
    {
        userService.updateMyInfoByEmail(userDetails.getUsername(), dto);
        return ResponseEntity.ok().build();
    }




}
