package com.example.back.admin.service;

import com.example.back.admin.dto.requestDTO.UserSignupRequestDto;
import com.example.back.admin.dto.requestDTO.UserUpdateDto;
import com.example.back.admin.dto.responseDTO.UserResponseDto;
import com.example.back.admin.entity.UserEntity;
import com.example.back.admin.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;


    // 회원 가입
    public Long signup(UserSignupRequestDto dto) {

        userRepository.findByEmail(dto.getEmail())
                .ifPresent( u -> {
                    throw new IllegalArgumentException("이미 존재하는 회원입니다.");});

        UserEntity user = UserEntity.builder()
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .nickname(dto.getNickname())
                .name(dto.getName())
                .phone(dto.getPhone())
                .address(dto.getAddress())
                .detailAddress(dto.getDetailAddress())
                .role(dto.getRole())
                .build();

        return userRepository.save(user).getId();

    }


    // 정보 조회
    public UserResponseDto getUser(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));

        return UserResponseDto.of(user);
    }

    // 이메일로 정보 조회
    public UserResponseDto getUserByEmail(String email) {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));

        return UserResponseDto.of(user);
    }

    // 이메일로 정보 수정
    @Transactional
    public void updateMyInfoByEmail(String email, UserUpdateDto dto) {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));

        user.updateProfile(
                dto.getNickname(),
                dto.getPhone(),
                dto.getAddress(),
                dto.getDetailAddress());
    }


    // 정보 수정
    @Transactional
    public void updateMyInfo(Long id, UserUpdateDto dto) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));

        user.updateProfile(
                dto.getNickname(),
                dto.getPhone(),
                dto.getAddress(),
                dto.getDetailAddress());
    }
}
