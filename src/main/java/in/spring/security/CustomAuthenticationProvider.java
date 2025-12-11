package in.spring.security;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import in.spring.entity.User;
import in.spring.repo.UserRepository;

@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {

	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private PasswordEncoder encoder;
	
	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		// TODO Auto-generated method stub
		String email = authentication.getName();
		String rawPassword =  authentication.getCredentials().toString();
		
		User user = userRepo.findByEmail(email);
		
		if(user==null) {
			throw new BadCredentialsException("User not found");
		}
		
		if(!encoder.matches(rawPassword, user.getPassword())) {
			throw new BadCredentialsException("Invalid password");
		}
		
		return new UsernamePasswordAuthenticationToken(email, null, Collections.singleton(new SimpleGrantedAuthority("ROLE_" + user.getRole())));
	}
	
	@Override
	public boolean supports(Class<?> authType) {
		// TODO Auto-generated method stub
		return UsernamePasswordAuthenticationToken.class.equals(authType);
	}
}


