package com.matpleb.githubersapi.security;

import javax.crypto.spec.SecretKeySpec;
import javax.inject.Singleton;
import java.nio.charset.StandardCharsets;
import java.security.Key;

@Singleton
public class SimpleKeyGenerator {

    private static final String SECRET_KEY = "ma-cle-secrete-tres-longue-pour-jwt-en-demo";

    public Key generateKey() {
        return new SecretKeySpec(
            SECRET_KEY.getBytes(StandardCharsets.UTF_8),
            "HmacSHA512"
        );
    }
}