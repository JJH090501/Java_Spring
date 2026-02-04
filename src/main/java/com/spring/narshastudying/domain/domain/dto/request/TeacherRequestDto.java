package com.spring.narshastudying.domain.domain.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TeacherRequestDto {

    private Long id;
    private String username;
    private String password;
}
