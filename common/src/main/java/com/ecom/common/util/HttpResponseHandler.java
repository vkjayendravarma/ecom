package com.ecom.common.util;

import com.ecom.common.dto.JsonHttpResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.net.URI;

public class HttpResponseHandler {

    public static ResponseEntity<JsonHttpResponse> success(Object data) {
        return ResponseEntity.status(HttpStatus.OK).body(JsonHttpResponse
                .builder()
                .status(200)
                .success(true)
                .data(data)
                .build());
    }

    public static ResponseEntity<JsonHttpResponse> successRedirect(Object data, String redirectURL) {
        return ResponseEntity.status(HttpStatus.SEE_OTHER)
                .location(URI.create(redirectURL))
                .body(JsonHttpResponse
                .builder()
                .status(303)
                .success(true)
                .data(data)
                .build());
    }
}
