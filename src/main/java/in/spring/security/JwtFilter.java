package in.spring.security;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import in.spring.entity.User;
import in.spring.repo.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private UserRepository userRepo;
	
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
		String header = request.getHeader("Authorization");
		
		String token = null;
		String email = null;
		
		if(header != null && header.startsWith("Bearer ")) {
			token = header.substring(7);
			String role = jwtUtil.extractRole(token);
			email = jwtUtil.extractEmail(token);
			User user = userRepo.findByEmail(email);
			
			if(user!=null && jwtUtil.validate(token, email)) {
				//SimpleGrantedAuthority authority = new SimpleGrantedAuthority(user.getRole());
				
				UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(email, null, Collections.singleton(new SimpleGrantedAuthority("ROLE_"+role)));
				
				SecurityContextHolder.getContext().setAuthentication(auth);
			}
			
		}
		
		chain.doFilter(request, response);
	}
}
