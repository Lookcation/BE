package com.example.backend.global.apipayload.code;

import lombok.Builder;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@Builder
public class ReasonDto {
    private final HttpStatus httpStatus;
    private final Boolean isSuccess;
    private final String code;
    private final String message;
}
