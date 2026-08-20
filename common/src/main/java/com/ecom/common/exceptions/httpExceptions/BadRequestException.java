package com.ecom.common.exceptions.httpExceptions;

import org.springframework.http.HttpStatus;

public class BadRequestException extends BaseHttpException {
    public BadRequestException(String message) {
        super(message);
        super.setStatusCode(400);
        super.setStatus(HttpStatus.BAD_REQUEST);
    }
}
