package com.example.demo.utill;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtill {

	private final String SECRET = "my-super-secret-key-is-long-enough-1234567890!@#";   //more thn 32 bits
	//now this string needs to be convert in key. So, 
	private final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());   //now we can pass this key inside .signWith()
	
	private final long ExpirationTime = 1000*60*60;  //1 hour
	
	public String generateToken(String username) {
		return Jwts.builder()
				.subject(username)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + ExpirationTime))
				.signWith(key, SignatureAlgorithm.HS256)
				.compact();
//		return "token";
	}
}
