package com.example.javamati_backend.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Base64;

import org.junit.jupiter.api.Test;
import org.springframework.core.env.StandardEnvironment;

class JwtUtilTests {

	@Test
	void generatedTokenCanBeParsed() {
		String secret = Base64.getEncoder().encodeToString(new byte[32]);
		JwtUtil jwtUtil = new JwtUtil(secret, new StandardEnvironment());

		String token = jwtUtil.generateToken("test-user");

		assertEquals("test-user", jwtUtil.extractUsername(token));
	}

	@Test
	void developmentProfileCanStartWithoutConfiguredSecret() {
		StandardEnvironment environment = new StandardEnvironment();
		environment.setDefaultProfiles("dev");
		JwtUtil jwtUtil = new JwtUtil("", environment);

		assertEquals("test-user", jwtUtil.extractUsername(jwtUtil.generateToken("test-user")));
	}
}
