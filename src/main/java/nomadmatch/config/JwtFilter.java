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

        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);

            try {
                boolean valido = jwtUtil.tokenValido(token);
                System.out.println("👉 [JWT FILTER] O Token é válido? " + valido);

                if (valido) {
                    String email = jwtUtil.extrairEmail(token);
                    System.out.println("👉 [JWT FILTER] Email extraído: " + email);

                    UserDetails userDetails = utilizadorService.loadUserByUsername(email);
                    UsernamePasswordAuthenticationToken auth =
                            new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                    auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    SecurityContextHolder.getContext().setAuthentication(auth);
                    System.out.println("✅ [JWT FILTER] Autenticação configurada com sucesso para: " + email);
                }
            } catch (Exception e) {
                System.err.println("❌ [JWT FILTER] EXCEÇÃO AO VALIDAR TOKEN: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("⚠️ [JWT FILTER] Pedido sem cabeçalho Authorization Bearer!");
        }

        filterChain.doFilter(request, response);
    }
}
