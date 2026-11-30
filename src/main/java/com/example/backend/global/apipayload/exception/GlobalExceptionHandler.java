package com.example.backend.global.apipayload.exception;

import com.example.backend.global.apipayload.ApiResponse;
import com.example.backend.global.apipayload.code.status.ErrorStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(GeneralException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusiness(GeneralException exception) {
        return ResponseEntity.status(exception.getCode().getReasonHttpStatus().getHttpStatus())
                .body(ApiResponse.onFailure(exception.getCode(), null));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Void>> handleBadRequest(IllegalArgumentException exception) {
        return ResponseEntity.badRequest().body(ApiResponse.onFailure(ErrorStatus._BAD_REQUEST, null));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleUnexpected(Exception exception) {
        if (exception instanceof ErrorResponse error) {
            int status = error.getStatusCode().value();
            for (ErrorStatus code : ErrorStatus.values()) {
                if (code.getHttpStatus().value() == status) {
                    return ResponseEntity.status(status).body(ApiResponse.onFailure(code, null));
                }
            }
            return ResponseEntity.status(status).body(new ApiResponse<>(false,
                    "COMMON" + status, "요청을 처리할 수 없습니다.", null));
        }
        log.error("Unhandled API exception", exception);
        return ResponseEntity.internalServerError()
                .body(ApiResponse.onFailure(ErrorStatus._INTERNAL_SERVER_ERROR, null));
    }
}
