package com.example.backend.global.apipayload;

import com.example.backend.global.apipayload.code.status.ErrorStatus;
import com.example.backend.global.apipayload.exception.GeneralException;
import com.example.backend.global.apipayload.exception.GlobalExceptionHandler;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;

class ApiResponseTests {
    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void successContainsResultAndCommonCode() {
        var response = ApiResponse.onSuccess("result");
        assertTrue(response.isSuccess());
        assertEquals("COMMON200", response.code());
        assertEquals("result", response.result());
    }

    @Test
    void businessFailurePreservesHttpStatus() {
        var response = handler.handleBusiness(new GeneralException(ErrorStatus._NOT_FOUND));
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertFalse(response.getBody().isSuccess());
        assertEquals("COMMON404", response.getBody().code());
        assertNull(response.getBody().result());
    }

    @Test
    void springHttpErrorsAreNotChangedToInternalServerError() {
        var response = handler.handleUnexpected(new ResponseStatusException(HttpStatus.METHOD_NOT_ALLOWED));
        assertEquals(HttpStatus.METHOD_NOT_ALLOWED, response.getStatusCode());
        assertEquals("COMMON405", response.getBody().code());
    }

    @Test
    void unexpectedFailureDoesNotExposeExceptionMessage() {
        var response = handler.handleUnexpected(new RuntimeException("secret"));
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals(ErrorStatus._INTERNAL_SERVER_ERROR.getMessage(), response.getBody().message());
    }
}
