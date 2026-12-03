package com.wwx.common;

import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Slf4j
public class JwtUtilsTest {

    private final JwtUtils jwtUtils = new JwtUtils();


    @Test
    public void test1(){
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", 1);
        claims.put("username", "wwx");

        String token = jwtUtils.buildToken(claims);
        log.info(token);

        Claims body = jwtUtils.parseToken(token);

        assertEquals(1, body.get("id", Integer.class));
        assertEquals("wwx", body.get("username", String.class));
        assertNotNull(body.getIssuedAt());
        assertNotNull(body.getExpiration());

    }
}
