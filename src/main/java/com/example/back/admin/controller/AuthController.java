package com.example.back.admin.controller;

import com.example.back.admin.dto.requestDTO.LoginRequestDto;
import com.example.back.admin.dto.responseDTO.TokenResponseDto;
import com.example.back.admin.service.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    //로그인
    @PostMapping("/login")
    public ResponseEntity<TokenResponseDto> login(
            @RequestBody LoginRequestDto dto,
            HttpServletResponse response
    ) {

        String[] tokens = authService.login(dto);

        // Refresh Token을 HttpOnly 쿠키에 설정
        ResponseCookie cookie = ResponseCookie.from("refreshToken", tokens[1])
                .httpOnly(true)
                .secure(true) // HTTPS 필수
                .path("/")
                .maxAge(7 * 24 * 60 * 60)
                .sameSite("Strict")
                .build();

        response.setHeader(HttpHeaders.SET_COOKIE, cookie.toString());


        return ResponseEntity.ok(TokenResponseDto.builder().accessToken(tokens[0]).build());

    }


    // 액세스 토큰 재발급
    @PostMapping("/reissue")
    public ResponseEntity<TokenResponseDto> reissue(
            @CookieValue(value = "refreshToken", required = false) String refreshToken
    ) {

        // 쿠키 없거나 만료
        if (refreshToken == null) {
            return ResponseEntity.status(401).build();
        }

        // 검증 후 액세스 토큰 발급
        String newAccessToken = authService.reissueAccessToken(refreshToken);

        return ResponseEntity.ok(TokenResponseDto.builder()
                .accessToken(newAccessToken)
                .build());

    }

    // 로그아웃
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletResponse response) {
        // Refresh Token 쿠키를 수명 0으로 설정하여 삭제
        ResponseCookie cookie = ResponseCookie.from("refreshToken", "")
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(0) // 유효시간을 0으로 설정
                .sameSite("Strict")
                .build();

        response.setHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        return ResponseEntity.ok().build();
    }
}
