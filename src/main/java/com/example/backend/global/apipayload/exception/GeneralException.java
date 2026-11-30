package com.example.backend.global.apipayload.exception;

import com.example.backend.global.apipayload.code.BaseErrorCode;
import lombok.Getter;

@Getter
public class GeneralException extends RuntimeException {
    private final BaseErrorCode code;

    public GeneralException(BaseErrorCode code) {
        super(code.getReasonHttpStatus().getMessage());
        this.code = code;
    }
}
