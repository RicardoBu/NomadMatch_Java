package nomadmatch.controller;

import nomadmatch.config.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    // POST /api/auth/login
    // Body: { "email": "...", "password": "..." }
    // Resposta: { "token": "eyJ..." }

    @Autowired
    private nomadmatch.service.UtilizadorService utilizadorService; // Garante que tens o service injetado no topo da classe!


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");
        String nome = body.get("nome");

        try {
            // Valida email + password contra a BD (usa o UtilizadorService + BCrypt)
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password)
            );
        } catch (AuthenticationException e) {
            return ResponseEntity.status(401).body(Map.of("erro", "Credenciais inválidas"));
        }

        nomadmatch.model.Utilizador utilizador = utilizadorService.buscarPorEmail(email);

        String token = jwtUtil.gerarToken(email);
        return ResponseEntity.ok(Map.of("token", token,
                "id", utilizador.getId(),
                "nome", utilizador.getNome()
                ));
    }
}
