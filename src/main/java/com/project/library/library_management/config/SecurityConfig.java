package com.project.library.library_management.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.http.HttpMethod.GET;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth
                        // allow static resources and login page without auth
                        .requestMatchers(
                                "/login",
                                "/error",
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/vendors/**",
                                "/build/**",
                                "/webjars/**"
                        ).permitAll()

                        // USER: μόνο list page
                        .requestMatchers(GET, "/books").hasAnyRole("USER", "ADMIN", "LIBRARIAN")

                        // ADMIN/LIBRARIAN: όλα τα υπόλοιπα book management
                        .requestMatchers("/books/**").hasAnyRole("ADMIN", "LIBRARIAN")

                        // (αν έχεις και authors αντίστοιχα)
                        .requestMatchers(GET, "/authors").hasAnyRole("USER", "ADMIN", "LIBRARIAN")
                        .requestMatchers("/authors/**").hasAnyRole("ADMIN", "LIBRARIAN")

                        .anyRequest().authenticated()
                )

                .formLogin(form -> form
                        .loginPage("/login")             // your Thymeleaf login.html
                        .loginProcessingUrl("/login")    // form th:action="@{/login}"
                        .defaultSuccessUrl("/", true)    // redirect after successful login
                        .failureUrl("/login?error")      // show error message
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )

                .csrf(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Demo users in memory – change to DB later
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails admin = User.withUsername("admin")
                .password(encoder.encode("admin123"))
                .roles("ADMIN")
                .build();

        UserDetails librarian = User.withUsername("librarian")
                .password(encoder.encode("lib123"))
                .roles("LIBRARIAN")
                .build();

        UserDetails user = User.withUsername("user")
                .password(encoder.encode("user123"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, librarian, user);
    }
}
