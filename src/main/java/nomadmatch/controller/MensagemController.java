package nomadmatch.controller;

import nomadmatch.dto.ChatDTO;
import nomadmatch.dto.OutroUtilizadorDTO;
import nomadmatch.model.Match;
import nomadmatch.model.Mensagem;
import nomadmatch.model.Utilizador;
import nomadmatch.repository.MatchRepository;
import nomadmatch.service.MensagemService;
import nomadmatch.service.UtilizadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/mensagens")


public class MensagemController {
    @Autowired
    private UtilizadorService utilizadorService;

    @Autowired
    private MensagemService mensagemService;

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private org.springframework.messaging.simp.SimpMessagingTemplate messagingTemplate;

    // GET /api/mensagens → buscar todas as mensagens
    @GetMapping
    public ResponseEntity<List<Mensagem>> listarMensagens() {
        return ResponseEntity.ok(mensagemService.listarTodos());
    }
    @GetMapping("/match/{matchId}")
    public ResponseEntity<ChatDTO> listarMensagensMatch(
            @PathVariable Long matchId,
            @AuthenticationPrincipal UserDetails userDetails) {

        String emailLogado = userDetails.getUsername();
        Utilizador utilizadorLogado = utilizadorService.buscarPorEmail(emailLogado);
        Long meuIdLogado = utilizadorLogado.getId();

        // 2. Procurar o Match na Base de Dados (Usando exceção padrão do Spring)
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Match não encontrado"));


        // 3. Segurança extra: Impedir que um intruso tente ler as mensagens deste Match
        if (!match.getUtilizador_a_id().equals(meuIdLogado) &&
                !match.getUtilizador_b_id().equals(meuIdLogado)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); // 403 se o Match não te pertencer!
        }

        // 4. Descobrir DINAMICAMENTE o ID do "Outro" utilizador neste Match
        Long outroId = match.getUtilizador_a_id().equals(meuIdLogado)
                ? match.getUtilizador_b_id()
                : match.getUtilizador_a_id();

        // 5. Usar o serviço para carregar o objeto Utilizador completo do "Outro"
        // Nota: Certifica-te de que o teu utilizadorService tem o método buscarPorId(Long id)
        Utilizador outroUtilizador = utilizadorService.buscarPorId(outroId);

        // 6. Mapear a primeira foto da lista para o DTO (Tratando o formato List<String> para String)
        String fotoPerfil = null;
        if (outroUtilizador.getFotos() != null && !outroUtilizador.getFotos().isEmpty()) {
            fotoPerfil = outroUtilizador.getFotos().get(0); // Pega na primeira foto
        }

        OutroUtilizadorDTO outroDTO = new OutroUtilizadorDTO(
                outroUtilizador.getId(),
                outroUtilizador.getNome(),
                fotoPerfil,
                outroUtilizador.getLocalizacao()
        );
        // 6. Ir buscar o histórico de mensagens deste match
        List<Mensagem> historico = mensagemService.buscarPorMatch(matchId);

        // 7. Montar o DTO final dinâmico para o React
        ChatDTO dadosDoChat = new ChatDTO(outroDTO, meuIdLogado, historico);

        return ResponseEntity.ok(dadosDoChat);
    }

    // GET /api/mensagens/1 → buscar mensagem por id
    @GetMapping("/{id}")
    public ResponseEntity<Mensagem> buscarMensagem(@PathVariable Long id) {
        return ResponseEntity.ok(mensagemService.buscarPorId(id));
    }

    // POST /api/mensagens → enviar mensagem
    @PostMapping
    public ResponseEntity<Mensagem> enviarMensagem(
            @RequestBody Mensagem mensagem,
            @AuthenticationPrincipal UserDetails userDetails) {

        // Buscar o utilizador logado para definir o remetente de forma segura
        String emailLogado = userDetails.getUsername();
        Utilizador utilizadorLogado = utilizadorService.buscarPorEmail(emailLogado);

        // Define o ID do remetente dinamicamente
        mensagem.setRemetente_id(utilizadorLogado.getId());

        // Guarda na base de dados
        Mensagem nova = mensagemService.enviarMensagem(mensagem);

        messagingTemplate.convertAndSend("/topic/chat." +nova.getMatchId(), nova);

        return ResponseEntity.status(HttpStatus.CREATED).body(nova);
    }

    // DELETE /api/mensagens/1 → apagar mensagem por id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagarMensagem(@PathVariable Long id) {
        mensagemService.apagar(id);
        return ResponseEntity.noContent().build();
    }
}
