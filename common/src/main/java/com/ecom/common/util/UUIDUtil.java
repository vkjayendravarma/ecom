package com.ecom.common.util;

import java.util.UUID;

public class UUIDUtil {
    public static String generate() {
        return UUID.randomUUID().toString();
    }

    public static UUID generateUUID() {
        return UUID.randomUUID();
    }
}
