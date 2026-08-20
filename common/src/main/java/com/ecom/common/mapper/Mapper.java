package com.ecom.common.mapper;

public interface Mapper<A, B>{
    B mapTo(A a);
    A mapFrom(B b);
}