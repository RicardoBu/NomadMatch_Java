package nomadmatch.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import nomadmatch.service.UtilizadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UtilizadorService utilizadorService;

    // 🟢 1. Ignora completamente rotas públicas para não processar tokens descartáveis/antigos
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String path = request.getServletPath();
        String method = request.getMethod();

        // Se for POST para criar utilizador ou rotas de autenticação, salta o filtro JWT
        return ("POST".equalsIgnoreCase(method) && (path.equals("/api/utilizadores") || path.equals("/utilizadores")))
                || path.startsWith("/api/auth/")
                || path.startsWith("/auth/");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // Preflight CORS: nunca bloquear/alterar OPTIONS
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            filterChain.doFilter(request, response);
            return;
        }
        // Lê o header Authorization
        String authHeader = request.getHeader("Authorization");

        // Se não tiver token, deixa o pedido passar (será bloqueado pelo SecurityConfig se a rota for protegida)
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Remove o prefixo "Bearer " para ficar só com o token
        String token = authHeader.substring(7);

        if (jwtUtil.tokenValido(token)) {
            String email = jwtUtil.extrairEmail(token);

            // Carrega o utilizador da BD e autentica-o no contexto do Spring Security
            UserDetails userDetails = utilizadorService.loadUserByUsername(email);
            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
            auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(auth);
        }

        filterChain.doFilter(request, response);
    }
}
