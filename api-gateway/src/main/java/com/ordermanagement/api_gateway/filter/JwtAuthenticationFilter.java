//package com.ordermanagement.api_gateway.filter;
//
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.web.server.ServerWebExchange;
//import org.springframework.web.server.WebFilter;
//import org.springframework.web.server.WebFilterChain;
//import reactor.core.publisher.Mono;
//
//import javax.crypto.SecretKey;
//import java.nio.charset.StandardCharsets;
//
//public class JwtAuthenticationFilter implements WebFilter {
//
//    @Value("${jwt.secret}")
//    private String secret;
//
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
//
//        String path = exchange.getRequest().getURI().getPath();
//
//        // Allow auth endpoints without JWT
//        if (path.startsWith("/auth")) {
//            return chain.filter(exchange);
//        }
//
//        String token = exchange.getRequest()
//                .getHeaders()
//                .getFirst(HttpHeaders.AUTHORIZATION);
//
//        if (token == null ) {
//            return unauthorized(exchange);
//        }
//
//
//        try {
//            SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
//            Jwts.parserBuilder().setSigningKey(secret).build().parseClaimsJws(token);
//
//        } catch (Exception e) {
//            return unauthorized(exchange);
//        }
//
//        return chain.filter(exchange);
//    }
//
//    private Mono<Void> unauthorized(ServerWebExchange exchange) {
//        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//        return exchange.getResponse().setComplete();
//    }
//}
