package com.ecom.common.exceptions.httpExceptions;

import org.springframework.http.HttpStatus;

public class InternalServerException extends BaseHttpException{
    public InternalServerException(String message) {
        super(message);
        super.setStatusCode(500);
        super.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
