package nomadmatch.config;

import nomadmatch.service.UtilizadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.http.HttpMethod;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Autowired
    private UtilizadorService utilizadorService;

    @Autowired
    private JwtFilter jwtFilter;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Rotas públicas — não precisam de token
    private static final String[] ROTAS_PUBLICAS = {
            "/api/auth/**"
    };

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Desativa CSRF — não necessário em REST APIs com JWT
            .csrf(csrf -> csrf.disable())
            // Configura CORS com o bean definido abaixo
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            // Define quais rotas precisam de autenticação
                .authorizeHttpRequests(auth -> auth
                                // 1. Permite pedidos OPTIONS de CORS em QUALQUER endpoint
                                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
//                        .requestMatchers(org.springframework.http.HttpMethod.OPTIONS, "/api/**").permitAll()
                        .requestMatchers(org.springframework.http.HttpMethod.POST,  "/api/utilizadores","/api/utilizadores/**").permitAll()
//                        .requestMatchers(org.springframework.http.HttpMethod.POST,)
                        .requestMatchers(ROTAS_PUBLICAS).permitAll()
                        .requestMatchers("/ws/**").permitAll()
                        .anyRequest().authenticated()

                )

                // Sem sessões — cada pedido é autenticado pelo token
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            // Injeta o filtro JWT antes do filtro padrão do Spring Security
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // Permite pedidos do React (localhost:5173)
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:5173", "http://127.0.0.1:5173", "https://nomadmatch.onrender.com" ));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE",  "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // Muda de "/api/**" para "/**"
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    // Usa BCrypt para verificar passwords (as passwords na BD devem estar em BCrypt)


    // Liga o UtilizadorService e o PasswordEncoder ao sistema de autenticação
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(utilizadorService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    // Necessário para usar no AuthController ao fazer login
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
