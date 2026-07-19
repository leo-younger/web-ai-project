package com.young;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

/**
 * JWT工具类，交由Spring容器管理
 */
@Component
public class JwtUtils {

    // 从yml读取密钥字符串
    @Value("${jwt.secret}")
    private String secretStr;

    // 从yml读取token过期时长
    @Value("${jwt.expire-time}")
    private long expireTime;

    // 生成加密密钥对象
    private SecretKey getSecretKey() {
    return Keys.hmacShaKeyFor(secretStr.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 生成JWT令牌
     * @param claims 自定义载荷数据
     * @return token字符串
     */
    public String generateToken(Map<String, Object> claims) {
    long now = System.currentTimeMillis();
    Date expireDate = new Date(now + expireTime);

    return Jwts.builder()
            .claims(claims)
            .expiration(expireDate)
            .signWith(getSecretKey())
            .compact();
    }

    /**
     * 解析token，获取全部载荷
     * @param token 前端传递的令牌
     * @return Claims载荷对象
     */
    public Claims parseToken(String token) {
    return Jwts.parser()
            .verifyWith(getSecretKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }

    /**
     * 根据key获取载荷里指定值
     */
    public Object getClaimValue(String token, String key) {
    Claims claims = parseToken(token);
    return claims.get(key);
    }
}