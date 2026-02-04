package com.spring.narshastudying.domain.jwt;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.Claims;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

    // 시크릿 키 사용, 어플리케이션 프로퍼티에 있음
    private final Key secretKey;

    // 토큰 유효 시간 / 1시간
    private final long validityInMilliseconds = 3600000;

    // 생성자에게서 비밀 키 초기화
    public JwtTokenProvider(@Value("${jwt.secret}") String secret) {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // JWT 토큰 생성
    public String createToken(String username, String role) {
        Date now = new Date();
        Date validity = new Date(now.getTime() + validityInMilliseconds);

        return Jwts.builder()
                .setSubject(username) // subject 로 유저 네 저장
                .claim("role", role) // 사용자 정보에 권한 추가
                .setIssuedAt(now) // 토큰 발급 시간
                .setExpiration(validity) // 토큰 만료 시간
                .signWith(secretKey, SignatureAlgorithm.HS512) // 서명 알고리즘과 키 설정
                .compact();
    }

        // 토큰에서 username 추출
        public String getUsername(String token) {
            return Jwts.parserBuilder() // getUsername()은 Subject(=사용자 식별자)를 사용해서 return으로 호출함.
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
        }

        // 토큰에서 role  추출
        public String getRole(String token) {
            Claims claims=Jwts.parserBuilder() // getRole()은 식별자로 따로 지정을 못해서 Claims로 직접 받는 값을 지정해줌
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();

                return claims.get("role", String.class);
        }

        /**
         * 빌더는 토큰에 관한 정보를 생성해 -> 토큰 생성
         * 파서 빌더는 토큰에 뭐가 들었는지 검증 하는 것
         * setSignKey는 scretKey 값을 키로 받는 것 (=set)
         * getSubject()는 식별자를 받는 것
         * 나머지는 깃헙 읽어보고, 인텔리제이가 표시해준 태그 보면서 공부하기 */

}
