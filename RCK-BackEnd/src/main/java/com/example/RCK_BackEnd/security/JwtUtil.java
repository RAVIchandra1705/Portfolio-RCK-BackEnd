package com.example.RCK_BackEnd.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

		//must be at least 32 characters long for HMAC-SHA256
		private static final String SECRET = "RCK_PortFolio_Super_Secret_JWT_Key_2026_Secure!";
		private static final long EXPIRATION_MS = 86400000;//24 HOURS
		
		private SecretKey getSigningKey() {
			return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
		}
		
		public String generateToken(String username) {
			return Jwts.builder()
					.subject(username)
					.issuedAt(new Date())
					.expiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
					.signWith(getSigningKey())
					.compact();
		}
		
		public String extractUsername(String token) {
			return Jwts.parser()
					.verifyWith(getSigningKey())
					.build()
					.parseSignedClaims(token)
					.getPayload()
					.getSubject();

		}
		
		public boolean validateToken(String token) {
			try {
				extractUsername(token);
				return true;
			}catch(Exception e) {
				return false;
			}
			
		}
}
