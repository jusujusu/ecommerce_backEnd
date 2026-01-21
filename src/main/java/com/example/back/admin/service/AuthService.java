package com.example.back.admin.service;

import com.example.back.admin.dto.requestDTO.LoginRequestDto;
import com.example.back.admin.entity.UserEntity;
import com.example.back.admin.repository.UserRepository;
import com.example.back.security.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthService {

    private final UserRepository userRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final BCryptPasswordEncoder passwordEncoder;


    // 로그인
    @Transactional
    public String[] login(LoginRequestDto dto) {
        UserEntity user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("이메일 또는 비밀번호 불일치"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("이메일 또는 비밀번호 불일치");
        }

        String accessToken = jwtTokenProvider.createAccessToken(user.getEmail(), user.getRole());
        String refreshToken = jwtTokenProvider.createRefreshToken(user.getEmail());

        return new String[]{accessToken, refreshToken};

    }


    // 토큰 재발급
    @Transactional
    public String reissueAccessToken(String refreshToken) {

        // 리프레쉬 토큰 유효성 검사
        if (refreshToken == null || !jwtTokenProvider.validateToken(refreshToken)) {
            throw new IllegalArgumentException("리프레쉬 토큰이 유효하지 않습니다.");

        }

        // 리프레쉬 토큰에서 이메일 추출
        String email = jwtTokenProvider.getEmail(refreshToken);


        // DB에서 유저 조회
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));


        // accessToken 생성
        return jwtTokenProvider.createAccessToken(user.getEmail(), user.getRole());

    }

}
