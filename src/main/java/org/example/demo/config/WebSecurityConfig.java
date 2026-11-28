
package org.example.demo.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.demo.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.csrf.CsrfException;

import java.io.IOException;
import java.time.LocalDateTime;

@Configuration
public class WebSecurityConfig {

    private final CustomUserDetailsService userDetailsService;

    public WebSecurityConfig(
            CustomUserDetailsService userDetailsService) {

        this.userDetailsService = userDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);

        provider.setPasswordEncoder(passwordEncoder());

        return provider;
    }

    @Bean
    public AuthenticationSuccessHandler authenticationSuccessHandler() {

        return (request, response, authentication) -> {

            boolean isAdmin = authentication
                    .getAuthorities()
                    .stream()
                    .anyMatch(authority ->
                            authority.getAuthority()
                                    .equals("ROLE_ADMIN"));

            if (isAdmin) {
                response.sendRedirect(
                        request.getContextPath() + "/admin"
                );
            } else {
                response.sendRedirect(
                        request.getContextPath() + "/user"
                );
            }
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .authenticationProvider(authenticationProvider())

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/",
                                "/register",
                                "/login",
                                "/css/**",
                                "/js/**",
                                "/assets/**",
                                "/kapcsolat",
                                "/adatbazis",
                                "/grafikonok",
                                "/rest"
                        ).permitAll()

                        .requestMatchers("/user", "/uzenetek")
                        .hasAnyRole("USER", "ADMIN")

                        .requestMatchers("/admin", "/admin/**")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/**")
                        .hasAnyRole("USER", "ADMIN")

                        .requestMatchers("/api/**")
                        .hasRole("ADMIN")

                        .anyRequest().authenticated()
                )

                .formLogin(form -> form
                        .loginPage("/login")
                        .successHandler(authenticationSuccessHandler())
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutSuccessUrl("/")
                        .permitAll()
                )

                .exceptionHandling(exception -> exception

                        // API - Nincs bejelentkezve
                        .defaultAuthenticationEntryPointFor(
                                (request, response, authException) ->
                                        writeJsonError(
                                                request,
                                                response,
                                                401,
                                                "Unauthorized",
                                                "A művelethez bejelentkezés szükséges!"
                                        ),
                                this::isApiRequest
                        )

                        // HTML - Felhasználói oldal
                        .defaultAuthenticationEntryPointFor(
                                (request, response, authException) ->
                                        response.sendRedirect(
                                                request.getContextPath()
                                                        + "/login"
                                        ),
                                request -> request.getRequestURI()
                                        .equals(request.getContextPath()
                                                + "/user")
                        )

                        // HTML - Adminisztrációs oldal
                        .defaultAuthenticationEntryPointFor(
                                (request, response, authException) ->
                                        response.sendRedirect(
                                                request.getContextPath() + "/"
                                        ),
                                request -> request.getRequestURI()
                                        .equals(request.getContextPath()
                                                + "/admin")
                        )

                        // Jogosultsági és CSRF-hibák
                        .accessDeniedHandler(
                                (request, response, accessDeniedException) -> {

                                    if (isApiRequest(request)) {

                                        String message =
                                                accessDeniedException
                                                        instanceof CsrfException
                                                        ? "Hiányzó vagy érvénytelen CSRF-token!"
                                                        : "Nincs jogosultságod a művelet végrehajtásához!";

                                        writeJsonError(
                                                request,
                                                response,
                                                403,
                                                "Forbidden",
                                                message
                                        );

                                    } else {

                                        response.sendRedirect(
                                                request.getContextPath() + "/"
                                        );
                                    }
                                }
                        )
                );

        return http.build();
    }

    // Annak ellenőrzése, hogy REST API kérés érkezett-e
    private boolean isApiRequest(HttpServletRequest request) {

        String apiPath = request.getContextPath() + "/api";

        return request.getRequestURI().equals(apiPath)
                || request.getRequestURI().startsWith(apiPath + "/");
    }

    // JSON formátumú biztonsági hibaválasz
    private void writeJsonError(
            HttpServletRequest request,
            HttpServletResponse response,
            int status,
            String error,
            String message) throws IOException {

        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String json = """
                {
                    "timestamp": "%s",
                    "status": %d,
                    "error": "%s",
                    "message": "%s",
                    "path": "%s"
                }
                """.formatted(
                LocalDateTime.now(),
                status,
                escapeJson(error),
                escapeJson(message),
                escapeJson(request.getRequestURI())
        );

        response.getWriter().write(json);
    }

    // Speciális karakterek kezelése JSON-ban
    private String escapeJson(String value) {

        StringBuilder result = new StringBuilder();

        for (char character : value.toCharArray()) {

            switch (character) {
                case '"' -> result.append("\\\"");
                case '\\' -> result.append("\\\\");
                case '\b' -> result.append("\\b");
                case '\f' -> result.append("\\f");
                case '\n' -> result.append("\\n");
                case '\r' -> result.append("\\r");
                case '\t' -> result.append("\\t");
                default -> {
                    if (character < 32) {
                        result.append(
                                String.format("\\u%04x", (int) character)
                        );
                    } else {
                        result.append(character);
                    }
                }
            }
        }

        return result.toString();
    }
}
