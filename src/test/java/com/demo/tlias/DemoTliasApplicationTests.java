package com.demo.tlias;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@SpringBootTest
class DemoTliasApplicationTests {

    @Test
    public void genJwt(){
        Map<String,Object> clamis = new HashMap<>();
        clamis.put("id","1");
        clamis.put("username","Tom");
        String jwt= Jwts.builder()
                .setClaims(clamis)
                .signWith(SignatureAlgorithm.HS256,"itheima")
                .setExpiration(new Date(System.currentTimeMillis()+12*3600*1000))
                .compact();
        System.out.println(jwt);
    }

    @Test
    public void testParseJwt(){
        Claims claims=Jwts.parser()
                .setSigningKey("itheima")
                .parseClaimsJws("eyJhbGciOiJIUzI1NiJ9.eyJpZCI6IjEiLCJleHAiOjE3NTk3MTc4OTYsInVzZXJuYW1lIjoiVG9tIn0.TaxiRyyy75haG0nOGSoNkzwx4jczLx97sjs8Mfrld88")
                .getBody();
        System.out.println(claims);
    }
}
