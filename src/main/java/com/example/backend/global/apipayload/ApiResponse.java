package com.example.backend.global.apipayload;

import com.example.backend.global.apipayload.code.BaseCode;
import com.example.backend.global.apipayload.code.BaseErrorCode;
import com.example.backend.global.apipayload.code.ReasonDto;
import com.example.backend.global.apipayload.code.status.SuccessStatus;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"isSuccess", "code", "message", "result"})
public record ApiResponse<T>(
        @JsonProperty("isSuccess") boolean isSuccess,
        String code,
        String message,
        @JsonInclude(JsonInclude.Include.NON_NULL) T result
) {
    public static <T> ApiResponse<T> onSuccess(T result) {
        return of(SuccessStatus._OK, result);
    }

    public static <T> ApiResponse<T> of(BaseCode code, T result) {
        ReasonDto reason = code.getReasonHttpStatus();
        return new ApiResponse<>(reason.getIsSuccess(), reason.getCode(), reason.getMessage(), result);
    }

    public static <T> ApiResponse<T> onFailure(BaseErrorCode code, T result) {
        ReasonDto reason = code.getReasonHttpStatus();
        return new ApiResponse<>(false, reason.getCode(), reason.getMessage(), result);
    }
}
