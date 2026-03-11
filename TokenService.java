package com.example.forum.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class TokenService {

private String secret="secret123";

public String generarToken(String usuario){

return JWT.create()
.withSubject(usuario)
.withIssuer("forum-api")
.withExpiresAt(Instant.now().plus(2,ChronoUnit.HOURS))
.sign(Algorithm.HMAC256(secret));

}

}