package in.spring.security;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

	@Autowired
	private JwtFilter jwtFilter;
	@Autowired
	private CustomAuthenticationProvider customAuthenticationProvider;
	
	
	
	@Bean
	public AuthenticationManager authenticationManager() {
		return new ProviderManager(List.of(customAuthenticationProvider));
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		http.csrf(csrf -> csrf.disable());
		http.headers(headers -> headers.frameOptions(frame -> frame.disable()));
		http.authorizeHttpRequests(authorize -> {
			authorize.requestMatchers("/h2-console/**").permitAll();
			authorize.requestMatchers("/auth/register", "/auth/login").permitAll();
			authorize.requestMatchers("/elections/**", "/candidates/**").hasRole("ADMIN");
			authorize.requestMatchers("/vote/**").hasRole("VOTER");
			authorize.anyRequest().authenticated();
		});
		
		
		http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
}
