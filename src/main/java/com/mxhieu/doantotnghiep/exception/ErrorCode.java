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
    INVALID_REFRESH_TOKEN(1001, "Refresh token is invalid or expired", HttpStatus.UNAUTHORIZED),

    // 🔽 Thêm 3 error code mới cho upload file
    FILE_NAME_EMPTY(1002, "File name must not be empty", HttpStatus.BAD_REQUEST),
    FILE_TYPE_INVALID(1003, "Invalid file type", HttpStatus.BAD_REQUEST),
    FILE_SIZE_EXCEEDED(1004, "File size must not exceed 100MB", HttpStatus.PAYLOAD_TOO_LARGE),


    COURSE_NOT_FOUND(1005, "Course not found", HttpStatus.NOT_FOUND);



    private final int code;
    private final String message;
    private final HttpStatusCode httpStatusCode;

    ErrorCode(int code, String message, HttpStatusCode httpStatusCode) {
        this.code = code;
        this.message = message;
        this.httpStatusCode = httpStatusCode;
    }
}
