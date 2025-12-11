package com.dimvxs.list;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	  @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		  http
          .csrf(csrf -> csrf.disable()) 
          .authorizeHttpRequests(auth -> auth
              .anyRequest().permitAll()
          );

	        return http.build();
	    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails alex = User.builder()
            .username("Alex")
            .password(passwordEncoder().encode("1234"))
            .roles("ADMIN")
            .build();

        UserDetails oleg = User.builder()
            .username("Oleg")
            .password(passwordEncoder().encode("oleg"))
            .roles("USER")
            .build();

        return new InMemoryUserDetailsManager(alex, oleg);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
