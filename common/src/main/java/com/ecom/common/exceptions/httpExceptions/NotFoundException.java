package com.ecom.common.exceptions.httpExceptions;

import org.springframework.http.HttpStatus;

public class NotFoundException extends BaseHttpException {

    public NotFoundException(String message) {
        super(message);
        super.setStatusCode(400);
        super.setStatus(HttpStatus.BAD_REQUEST);
    }
}
