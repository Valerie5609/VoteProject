package com.valerie.voteproject.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * @author Valerie
 * @date 2026/3/23 -16:56
 */
@Slf4j
@Component
public class JwtUtils {
    @Value("${jwt.secret}")
    private  String SECRET;
    @Value("${jwt.token_heard}")
    private  String TOKENHEARD;
    @Value("${jwt.expire_time}")
    private Long EXPTIME;

    /**
     * 生成Token（带前缀，比如返回 "Bearer xxx.xxx.xxx"）
     */
    public String getToken(String userName, Integer userId) {
        // 参数校验
        if (userName == null || userName.trim().isEmpty()) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        if (userId == null || userId <= 0) {
            throw new IllegalArgumentException("用户ID必须是正整数");
        }

        try {
            // 生成密钥
            SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());

            // 安全初始化时间（无废弃方法，无类型错误）
            Date now = new Date(System.currentTimeMillis());
            Date expireDate = new Date(System.currentTimeMillis() + EXPTIME);

            // 构建Token
            String token = Jwts.builder()
                    .setSubject(userName) // 用户名
                    .claim("userId", userId) // 用户ID
                    .setIssuedAt(now) // 签发时间
                    .setExpiration(expireDate) // 过期时间
                    .signWith(key) // 签名
                    .compact();

            // 拼接Token前缀（比如 "Bearer " + token，前后端统一）
            return TOKENHEARD + " " + token;
        } catch (Exception e) {
            throw new RuntimeException("生成Token失败：" + e.getMessage(), e);
        }
    }

    /**
     * 解析Token（移除前缀后解析）
     */
    public Claims getTokenBody(String token) {
        try {
            // 移除Token前缀（比如去掉"Bearer "）
            String pureToken = token.replace(TOKENHEARD + " ", "");
            SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
            return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(pureToken)
                    .getBody();
        } catch (Exception e) {
            throw new RuntimeException("token失效,请重新登录", e);
        }
    }

    /**
     * 获取用户ID（解析自定义载荷）
     */
    public String getUserId(String token) {
        return getTokenBody(token).get("userId").toString();
    }

    /**
     * 获取用户名
     */
    public String getUserName(String token) {
        return getTokenBody(token).getSubject();
    }

    /**
     * 验证Token合法性
     */
    public boolean isValidToken(String token, HttpServletRequest request) {
        try {
            getTokenBody(token); // 解析成功即合法
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * 从Request头获取Token（比如从Authorization头读取）
     */
    public String getTokenFromRequest(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith(TOKENHEARD + " ")) {
            return authHeader;
        }
        return null;
    }
}