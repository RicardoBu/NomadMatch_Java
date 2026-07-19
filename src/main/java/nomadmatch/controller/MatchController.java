package nomadmatch.controller;

import nomadmatch.model.Match;
import nomadmatch.model.Utilizador;
import nomadmatch.service.MatchService;
import nomadmatch.service.UtilizadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    @Autowired
    private MatchService matchService;

    @Autowired
    private UtilizadorService utilizadorService;

    // GET /api/matches → buscar todos os matches
    @GetMapping
    public ResponseEntity<nomadmatch.dto.MatchResponseDTO> listarMatches(Principal principal) {
        String emailLogado = principal.getName();
        Utilizador utilizadorLogado = utilizadorService.buscarPorEmail(emailLogado);
        Long utilizadorId = utilizadorLogado.getId();

        nomadmatch.dto.MatchResponseDTO response = matchService.obterMatchesFormatadosParaFrontend(utilizadorId);
        return ResponseEntity.ok(response);
    }

    // GET /api/matches/1 → buscar match por id
    @GetMapping("/{id}")
    public ResponseEntity<Match> buscarMatch(@PathVariable Long id) {
        return ResponseEntity.ok(matchService.buscarPorId(id));
    }

    // POST /api/matches → criar match
    @PostMapping
    public ResponseEntity<Match> criarMatch(@RequestBody Match match) {
        Match novo = matchService.criarMatch(match);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    // DELETE /api/matches/1 → apagar match por id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagarMatch(@PathVariable Long id) {
        matchService.apagar(id);
        return ResponseEntity.noContent().build();
    }
}
