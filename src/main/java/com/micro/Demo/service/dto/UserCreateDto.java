package com.micro.Demo.service.dto;

import java.util.List;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCreateDto {
    private String username;
    private String password;
    private String email;
    private Integer edad;
    private List<String> roles;
}
