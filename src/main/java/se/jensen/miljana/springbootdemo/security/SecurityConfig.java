package se.jensen.miljana.springbootdemo.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@EnableMethodSecurity
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable());
        http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/swagger-ui.html"
                        ).permitAll()
                        .requestMatchers(HttpMethod.POST, "/users").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN") // Endast ADMIN kan nå /admin
                        .requestMatchers("/users/**").hasAnyRole("USER", "ADMIN") //USER och ADMIN kan nå /user
                        .requestMatchers("/public/**").permitAll()//Ingen autentisering för att nå public

                        .anyRequest().authenticated()) //Alla andra URL:er kräver inloggning

                .httpBasic(Customizer.withDefaults())
                .formLogin(Customizer.withDefaults());

        return http.build();

    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}


//        http.csrf(csrf -> csrf.disable());
//        http.authorizeHttpRequests(auth -> auth
//                        .requestMatchers(HttpMethod.POST, "/users").permitAll()
//                        .requestMatchers("/swagger-ui/**",
//                                "/v3/api-docs/**",
//                                "/swagger-ui.html")
//                        .permitAll()
//                        .anyRequest().authenticated())
//                .formLogin(Customizer.withDefaults());
//        return http.build();
