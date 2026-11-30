package com.example.backend.global.apipayload.code;

public interface BaseCode {
    ReasonDto getReasonHttpStatus();

    default ReasonDto getReason() {
        ReasonDto reason = getReasonHttpStatus();
        return ReasonDto.builder()
                .isSuccess(reason.getIsSuccess())
                .code(reason.getCode())
                .message(reason.getMessage())
                .build();
    }
}
