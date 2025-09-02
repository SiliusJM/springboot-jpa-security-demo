package com.micro.Demo.service.dto;

import java.util.List;

import com.micro.Demo.enums.StatusEnum;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserUpdateDto {
    private String email;
    private Integer edad;
    private String username;
    private List<String> roles;
    private Boolean disabled;
    private StatusEnum status;
}

