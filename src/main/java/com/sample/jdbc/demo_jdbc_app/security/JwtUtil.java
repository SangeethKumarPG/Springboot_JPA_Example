package com.sample.jdbc.demo_jdbc_app.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	@Value("${jwt.secret}")
	String secret;
	
	@Value("${jwt.expiration}")
	long expiration;
	
	private SecretKey getSigningKey() {
		return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}
	
	public String generateToken(String userName) {
		return Jwts.builder().subject(userName).expiration(new Date(System.currentTimeMillis() + expiration))
				.signWith(getSigningKey()).compact();
	}
	
	public String getUserNameFromToken(String token) {
		return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload().getSubject();
	}
	
	public boolean isTokenExpired(String token) {
		Date expirationDate = Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload().getExpiration();
		return expirationDate.before(new Date());
	}
	
	public boolean validateToken(String token, String userName) {
		String tokenUserName = getUserNameFromToken(token);
		return (tokenUserName.equals(userName) && !isTokenExpired(token));
	}
}
