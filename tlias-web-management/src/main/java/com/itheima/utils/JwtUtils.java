package com.itheima.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

/**
 * JWT令牌操作工具类
 */
public class JwtUtils {

    // 加密秘钥（与测试类保持一致）
    private static final String SECRET_KEY = "aXRoZWltYQ==";

    // 令牌过期时间：12小时（单位：毫秒）
    private static final long EXPIRATION_TIME = 12 * 60 * 60 * 1000;

    /**
     * 生成JWT令牌
     * @param claims 自定义载荷信息
     * @return 生成的JWT令牌字符串
     */
    public static String generateToken(Map<String, Object> claims) {
        // 计算过期时间（当前时间 + 12小时）
        Date expirationDate = new Date(System.currentTimeMillis() + EXPIRATION_TIME);

        return Jwts.builder()
                .setClaims(claims) // 设置自定义载荷
                .setExpiration(expirationDate) // 设置过期时间
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY) // 设置签名算法和秘钥
                .compact(); // 生成令牌
    }

    /**
     * 解析JWT令牌
     * @param token 待解析的JWT令牌字符串
     * @return 解析后的载荷信息（Claims对象）
     */
    public static Claims parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY) // 设置签名秘钥（与生成时一致）
                .parseClaimsJws(token) // 解析令牌
                .getBody(); // 获取载荷信息
    }
}