package app.config;

import app.security.JwtFilter;
import app.security.JwtService;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
class SecurityConfig {

  @Bean
  PasswordEncoder encoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  SecurityFilterChain chain(HttpSecurity http, JwtService jwt) throws Exception {
    return http
      .csrf(c -> c.disable())
      .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
      .authorizeHttpRequests(a ->
        a
          .requestMatchers(
            "/api/auth/**",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/v3/api-docs/**",
            "/error"
          )
          .permitAll()
          .requestMatchers(HttpMethod.GET, "/api/offers")
          .permitAll()
          .requestMatchers(HttpMethod.POST, "/api/offers")
          .hasRole("PROVIDER")
          .requestMatchers(HttpMethod.POST, "/api/offers/*/book")
          .hasRole("USER")
          .anyRequest()
          .authenticated()
      )
      .addFilterBefore(new JwtFilter(jwt), UsernamePasswordAuthenticationFilter.class)
      .build();
  }
}
