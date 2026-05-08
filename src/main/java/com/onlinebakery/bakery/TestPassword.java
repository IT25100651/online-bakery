package com.onlinebakery.bakery;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class TestPassword {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder =
                new BCryptPasswordEncoder();

        String password =
                encoder.encode("admin123");

        System.out.println(password);
    }
}