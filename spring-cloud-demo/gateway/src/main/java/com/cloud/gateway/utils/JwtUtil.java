package com.cloud.gateway.utils;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: xiaolu
 * Date: 2026-07-15
 * Time: 17:45
 */



import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;


public class JwtUtil {


    private static final String SECRET =
            "12345678901234567890123456789012";



    public static Claims parse(String token){


        return Jwts.parserBuilder()
                .setSigningKey(
                        SECRET.getBytes()
                )
                .build()
                .parseClaimsJws(token)
                .getBody();

    }

}

