package com.micro.Demo.service.dto;

import java.time.Instant;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse<T> {
    private boolean success;
    private T data;
    private String error;
    private Instant timestamp;

    public static <T> ApiResponse<T> ok(T data) {
        return ApiResponse.<T>builder().success(true).data(data).timestamp(Instant.now()).build();
    }

    public static <T> ApiResponse<T> fail(String error) {
        return ApiResponse.<T>builder().success(false).error(error).timestamp(Instant.now()).build();
    }
}
