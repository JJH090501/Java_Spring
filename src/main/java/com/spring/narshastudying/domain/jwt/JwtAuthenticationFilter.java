package com.spring.narshastudying.domain.jwt;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    // JWT 기능 제공 클래스
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        // 현재 요청 URL
        String path = request.getRequestURI();

        // 로그인은 검증 넘기기
        if (path.equals("/teachers/login")) {
            filterChain.doFilter(request, response); // filterChain.doFilter() 는 이 url로 가는 건, 검증을 넘어가기 라는 뜻
            return;
        }

        // Authorization헤더 가져오기
        String authHeader = request.getHeader("Authorization");

        // Bearer(=사용자 인증 토큰임을 인증 / 예시: " 나는 이 토큰을 가진 사용자 입니다 " 를 나타냄) 이 존재할 때
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7); // 7번 인덱스부터 잘라 왜냐면 앞엔 Bearer 이니깐 토큰 값만 추출

            // 클래스.함수 는 클래스 안의 함수를 실행 시키는 문법임. 따라서 아래 코드는 프로바이더에서 겟 함수를 실행시켜 유저네임과 역할을 받는 코드
            String username = jwtTokenProvider.getUsername(token);
            String role = jwtTokenProvider.getRole(token);

            if (username != null && role != null) { // UsernamePasswordAuthenticationToken = 유저이름과 비번 기반으로 인증 정보를 담는 토큰
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                username, // 인증된 사용자 정보 객체 담음, principal
                                null, // 비번 안 담음. 토큰이니깐
                                List.of(new SimpleGrantedAuthority(role)) // 권한 지정해줌
                        );

                // 인증 객체에 요청 정보 추가
                authentication.setDetails(new WebAuthenticationDetails(request));


                /* SecurityContextHolder에 인증 정보 저장
                * 시큐리티 컨택스트 홀더는 노피티 왈 =
                * 역할
                1.	현재 요청을 수행하는 사용자 정보를 보관
                •	로그인된 사용자 정보(Authentication)
                •	권한(authorities)
                •	추가 정보(details)
                2.	어디서든 접근 가능
                •	Controller, Service, Filter 등에서 SecurityContextHolder.getContext().getAuthentication()으로 현재 로그인 사용자 정보를 가져올 수 있음
                 */

                SecurityContextHolder.getContext().setAuthentication(authentication);

                /** SecurityContext = 현재 요청의 인증 환경 정보
                 * Context = 프로그래밍에서 현재 상황이나 환경을 담고 있는 객체
                 * Holder = 무언가를 보관하고 관리하는 객체
                 */
            }


        }


    }
}

/**
 *  비유
 * 	•	Authentication = “보안 출입 카드”
 * 	•	principal = “주인 신분증”
 * 	•	authorities = “권한 카드”
 * 	왠일로 GPT 일 잘하냐
 * 	*/


