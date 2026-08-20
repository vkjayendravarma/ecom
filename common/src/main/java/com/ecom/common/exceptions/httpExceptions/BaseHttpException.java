package com.ecom.common.exceptions.httpExceptions;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Setter
@Getter
public class BaseHttpException extends RuntimeException{
    int statusCode;
    HttpStatus status;
    public BaseHttpException(String message) {
        super(message);
        this.statusCode = 500;
        this.status=HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
