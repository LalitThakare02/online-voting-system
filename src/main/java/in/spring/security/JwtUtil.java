package in.spring.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(
			"my-super-secret-key-which-is-long-enough-1234567890".getBytes()
			);
	private final long EXPIRE_TIME = 24*60*60*1000;
	
	public String generateToken(String email, String role) {
		return Jwts.builder()
				.setSubject(email)
				.claim("role", role)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + EXPIRE_TIME))
				.signWith(SECRET_KEY)
				.compact();
	}
	
	private Claims getClaims(String token) {
		return Jwts.parserBuilder()
				 .setSigningKey(SECRET_KEY)
				 .build()
				 .parseClaimsJws(token)
				 .getBody();
	}
	
	public String extractEmail(String token) {
		return getClaims(token).getSubject();
	}
	
	public String extractRole(String token) {
		return getClaims(token).get("role", String.class);
	}
	
	public boolean isExpired(String token) {
		return getClaims(token).getExpiration().before(new Date());
	}
	
	public boolean validate(String token, String email) {
		return (extractEmail(token).equals(email) && !isExpired(token));
	}
}
