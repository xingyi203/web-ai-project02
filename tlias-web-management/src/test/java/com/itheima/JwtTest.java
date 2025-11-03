package com.itheima;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    /**
     * 生成jwt令牌
     */

    @Test
    public void testGenerateJwt() {
        Map<String, Object> DataMap = new HashMap<>();
        DataMap.put("id", 1);
        DataMap.put("username", "admin");
        String jwt = Jwts.builder().signWith(SignatureAlgorithm.HS256, "aXRoZWltYQ==")//加密算法和密钥
                .addClaims(DataMap)//添加自定义信息
                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))//设置过期时间
                .compact();//生成令牌
        System.out.println(jwt);
    }

    /**
     * 解析jwt令牌
     */
    @Test
    public void testParseJwt() {
        String token ="eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc2MjE2Njk2MX0.Z3oBuolB1wFFh0NW6lRmGwTt-WJlsN79vFjdh_S7v30";
        Claims claims = Jwts.parser().setSigningKey("aXRoZWltYQ==")
                .parseClaimsJws(token)
                .getBody();
        System.out.println(claims);
    }
}
