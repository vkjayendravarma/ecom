package com.ecom.common.dto;

import lombok.Builder;

@Builder
public record JsonHttpResponse(
    Object data,
    int status,
    boolean success
){}
