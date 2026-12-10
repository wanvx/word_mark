package com.wwx.common;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.Date;
import java.util.Map;

@Component
public class JwtUtils {

    @Value("${jwt.secret}")
    private String key;
    private long expireMillis = 3600 * 1000 * 24 * 7;

    public String buildToken(Map<String, Object> claims) {

        return Jwts.builder()
                .setClaims(claims)//放入自定义载荷内容
                .setIssuedAt(new Date())//设置签发时间
                .setExpiration(new Date(System.currentTimeMillis() + expireMillis))//设置过期时间
                .signWith(SignatureAlgorithm.HS256, key)//执行签名
                .compact();//组装
    }

    public Claims parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(key)
                .parseClaimsJws(token)//用header和payload重新加密并且对比签名，返回header和payload
                .getBody();//取出payload并且以Claims对象返回
    }

}
