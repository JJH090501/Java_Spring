package com.spring.narshastudying.domain.client.dto.response;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class TeacherResponseDto {

    private String username;
    private String password;
    private String role;
}
