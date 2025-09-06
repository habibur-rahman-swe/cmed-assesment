
package com.cdme.pres.app.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {

	private final UserDetailsService userDetailsService;
	private final PasswordEncoder passwordEncoder;

	public SecurityConfig(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
		this.userDetailsService = userDetailsService;
		this.passwordEncoder = passwordEncoder;
	}

	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(userDetailsService); // Ensure correct implementation
		authProvider.setPasswordEncoder(passwordEncoder);
		return authProvider;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(
				auth -> auth.requestMatchers("/login", "/h2-console/**", "/swagger-ui/**", "/v3/api-docs/**").permitAll().anyRequest().authenticated())
				.formLogin(form -> form.loginPage("/login") // custom login page
						.defaultSuccessUrl("/prescriptions", true).permitAll())
				.logout(logout -> logout
			            .logoutUrl("/logout")
			            .logoutSuccessUrl("/login?logout")
			            .invalidateHttpSession(true)
			            .deleteCookies("JSESSIONID")
			            .permitAll())
				.sessionManagement(session -> session
			            .invalidSessionUrl("/login?timeout")   // redirect when session expires
			            .maximumSessions(1)                    // optional: allow only 1 session per user
			        );

		// Updated frameOptions method
		http.headers(headers -> headers.frameOptions(frameOptions -> frameOptions.disable()));

		return http.build();
	}
}
