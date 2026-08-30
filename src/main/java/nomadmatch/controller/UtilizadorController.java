package nomadmatch.controller;

import nomadmatch.dto.RegistoDTO;
import nomadmatch.model.Utilizador;
import nomadmatch.service.UtilizadorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/utilizadores")
public class UtilizadorController {

    @Autowired
    private UtilizadorService utilizadorService;

    // GET /api/utilizadores
    @GetMapping
    // carrega os perfis disponiveis de acordo com o genero, generoDesejado, idade e distancia
    // tenho de ver como faço quando nao ha valor min ou maximo para idade ou distancia
    public ResponseEntity<List<Utilizador>> listarUtilizadores(
            Principal principal,
            @RequestParam(required = false) int idadeMin,
            @RequestParam(required = false) Integer idadeMax,
            @RequestParam int distanciaMin,
            @RequestParam(required = false) Integer distanciaMax) {

        String emailLogado = principal.getName();
        Utilizador logado = utilizadorService.buscarPorEmail(emailLogado);

        List<Utilizador> disponiveis = utilizadorService.listarPerfisDisponiveis(
                logado.getId(),
                idadeMin,
                idadeMax,
                distanciaMin,
                distanciaMax);

        return ResponseEntity.ok(disponiveis);
    }



    @GetMapping("/me")
// carrega os dados do perfil logado em eitprofile.tsx
    public ResponseEntity<Utilizador> obterPerfilLogado(Authentication authentication) {
        if(authentication == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String email = authentication.getName();
        Utilizador utilizador = utilizadorService.buscarPorEmail(email);

        return ResponseEntity.ok(utilizador);
    }

    // GET /api/utilizadores/1
    @GetMapping("/{id}")
    public ResponseEntity<Utilizador> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(utilizadorService.buscarPorId(id));
    }

    // POST /api/utilizadores
    @PostMapping( consumes = {"multipart/form-data"})
    public ResponseEntity<Utilizador> criar(@ModelAttribute RegistoDTO dto) {
        Utilizador novo = utilizadorService.registar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    @PutMapping("/me")
    public ResponseEntity<Utilizador> atualizarPerfil(
            @ModelAttribute RegistoDTO dto,
            Authentication authentication // O Spring descobre o utilizador pelo Token JWT!
    ) {
        String email = authentication.getName();
        Utilizador utilizadorAtualizado = utilizadorService.actualizar(email, dto);
        return ResponseEntity.ok(utilizadorAtualizado);
    }

    // DELETE /api/utilizadores/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        utilizadorService.apagar(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> removerPerfil(Authentication authentication) {
    // anotacao para injectar utilizador autenticado

        // 1. Vai buscar o email do token/sessão
        String email = authentication.getName();

        // 2. Procura o utilizador na BD para obter o ID
        Utilizador utilizador = utilizadorService.buscarPorEmail(email);
        utilizadorService.apagar(utilizador.getId());

        return ResponseEntity.noContent().build();


    }
}
