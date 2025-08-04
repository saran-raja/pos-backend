package com.pos.pos.utility;

import java.util.UUID;

public class RandomIdGenerator {

    public static String generateCustomerCode() {
        String uuid = UUID.randomUUID().toString().replace("-", "");

        return "CUS" + uuid.substring(0, 6);
    }
}
