package com.project.infrastructure.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
@EnableWebSecurity
public class SecurityConfig {
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final RateLimitFilter rateLimitFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter,
                          RateLimitFilter rateLimitFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.rateLimitFilter = rateLimitFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.csrf(csrf -> csrf.disable()
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        //admin
                        .requestMatchers("/userAccountAdmin/**").hasRole("ADMIN")
                        .requestMatchers("/employeeAdmin/**").hasRole("ADMIN")
                        .requestMatchers("/employmentContractAdmin/**").hasRole("ADMIN")
                        .requestMatchers("/departmentAdmin/**").hasRole("ADMIN")
                        .requestMatchers("/userSessionAdmin/**").hasRole("ADMIN")


                        //hr and admin
                        .requestMatchers("/userAccountManagement/**").hasAnyRole("ADMIN", "HR")
                        .requestMatchers("/employeeManagement/**").hasAnyRole("ADMIN", "HR")
                        .requestMatchers("/employmentContractManagement/**").hasAnyRole("ADMIN", "HR")
                        .requestMatchers("/salaryHistoryManagement/**").hasAnyRole("ADMIN", "HR")
                        .requestMatchers("/departmentManagement/**").hasAnyRole("ADMIN", "HR")
                        .requestMatchers("/auditLogManagement/**").hasAnyRole("ADMIN", "HR")
                        .requestMatchers("/attendanceManagement/**").hasAnyRole("ADMIN", "HR")


                        //all
                        .requestMatchers("/userAccount/**").hasAnyRole("ADMIN", "HR", "EMPLOYEE")
                        .requestMatchers("/employmentContract/**").hasAnyRole("ADMIN", "HR", "EMPLOYEE")
                        .requestMatchers("/salaryHistory/**").hasAnyRole("ADMIN", "HR", "EMPLOYEE")
                        .requestMatchers("/department/**").hasAnyRole("ADMIN", "HR", "EMPLOYEE")
                        .requestMatchers("/attendance/**").hasAnyRole("ADMIN", "HR", "EMPLOYEE")

                        .requestMatchers("/authorize/**").permitAll()


                        .anyRequest().authenticated()
                ).addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterAfter(rateLimitFilter, JwtAuthenticationFilter.class);

        return httpSecurity.build();
    }

}
