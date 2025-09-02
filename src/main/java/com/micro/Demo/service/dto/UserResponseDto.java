package com.micro.Demo.service.dto;

import java.util.List;
import com.micro.Demo.enums.StatusEnum;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDto {
    private Long id;
    private String username;
    private String email;
    private Integer edad;
    private Boolean disabled;
    private StatusEnum status;
    private List<String> roles;
}
