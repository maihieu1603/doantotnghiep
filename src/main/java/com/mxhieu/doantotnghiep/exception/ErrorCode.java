package com.mxhieu.doantotnghiep.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public enum ErrorCode {
    EMAIL_ALREADY_EXISTS(400, "Email already exists", HttpStatus.BAD_REQUEST),
    INVALID_OTP(401, "Invalid or expired OTP", HttpStatus.UNAUTHORIZED),
    ROLE_NOT_FOUND(404, "Role not found", HttpStatus.NOT_FOUND),
    LOG_IN_FAILED(401, "Log in failed. Invalid email or password", HttpStatus.UNAUTHORIZED),
    USER_NOT_EXISTS(404, "User not found", HttpStatus.NOT_FOUND),
    PASSWORD_NOT_MATCH(400, "Current password is incorrect", HttpStatus.BAD_REQUEST),
    USER_NOT_FOUND(404, "User not found", HttpStatus.NOT_FOUND),
    UNAUTHORIZED(403, "you do not hava permission", HttpStatus.FORBIDDEN),
    UNAUTHENTICATED(401, "you are not authenticated", HttpStatus.UNAUTHORIZED),
    INVALID_REFRESH_TOKEN(1001, "Refresh token is invalid or expired", HttpStatus.UNAUTHORIZED);



    private final int code;
    private final String message;
    private final HttpStatusCode httpStatusCode;

    ErrorCode(int code, String message, HttpStatusCode httpStatusCode) {
        this.code = code;
        this.message = message;
        this.httpStatusCode = httpStatusCode;
    }
}
