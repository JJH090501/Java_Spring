package com.spring.narshastudying.domain.domain.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TeacherResponseDto {
    private Long id;
    private String username;
    private String password;
    private String role;
}
