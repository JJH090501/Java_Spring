package com.spring.narshastudying.domain.client.controller;

import com.spring.narshastudying.domain.client.dto.request.TeacherRequestDto;
import com.spring.narshastudying.domain.client.dto.response.TeacherResponseDto;
import com.spring.narshastudying.domain.domain.entity.Teacher;
import com.spring.narshastudying.domain.domain.repository.TeacherRepository;
import com.spring.narshastudying.domain.domain.service.TeacherService;
import com.spring.narshastudying.domain.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherRepository teacherRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;



    // 로그인 API
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody TeacherRequestDto teacherRequestDto) {
        // 사용자 먼저 조회
        Teacher teacher = teacherRepository.findByUsername(teacherRequestDto.getUsername());
        // 사용자가 없거나 비밀번호가 틀린 경우
        if (teacher == null || !passwordEncoder.matches(teacherRequestDto.getPassword(), teacher.getPassword())) {
            return ResponseEntity.status(401).body("아이디 또는 비밀번호가 일치하지 않습니다.");
        }

        // JWT 토큰 생성
        String token = jwtTokenProvider.createToken(teacher.getUsername(), teacher.getRole());

        // 응답 DTO 생성
        TeacherResponseDto response = new TeacherResponseDto(
                "로그인 성공",
                teacher.getUsername(),
                token
        );

        return ResponseEntity.ok(response);

    }
}
