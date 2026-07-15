package com.cloud.gateway;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-15
 * Time: 17:04
 */
public class JwtTest {


    public static void main(String[] args) {


        String token =
                Jwts.builder()
                        .setSubject("10001")
                        .signWith(
                                Keys.hmacShaKeyFor(
                                        "12345678901234567890123456789012"
                                                .getBytes()
                                )
                        )
                        .compact();


        System.out.println(token);

    }

}
