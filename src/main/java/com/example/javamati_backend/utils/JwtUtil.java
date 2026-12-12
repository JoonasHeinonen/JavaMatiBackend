package com.example.javamati_backend.utils;

import java.util.Date;

import javax.crypto.SecretKey;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private static final Logger logger = LoggerFactory.getLogger(JwtUtil.class);

	private final SecretKey signingKey;

	public JwtUtil(@Value("${jwt.secret:}") String secret, Environment environment) {
		if (secret.isBlank()) {
			if (!environment.acceptsProfiles(Profiles.of("dev"))) {
				throw new IllegalStateException("JWT_SECRET must be configured outside the dev profile");
			}
			this.signingKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);
			logger.warn("JWT_SECRET is unset; using an ephemeral development key. Tokens will be invalid after restart.");
		} else {
			this.signingKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
		}
	}

	public String generateToken(String username) {
		Date now = new Date();
		return Jwts.builder()
			.subject(username)
			.issuedAt(now)
			.expiration(new Date(now.getTime() + 10L * 60 * 60 * 1000))
			.signWith(signingKey)
			.compact();
	}

	public String extractUsername(String token) {
		return Jwts.parser()
			.verifyWith(signingKey)
			.build()
			.parseSignedClaims(token)
			.getPayload()
			.getSubject();
	}
}