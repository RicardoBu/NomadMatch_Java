package nomadmatch.service;

import nomadmatch.dto.MatchResponseDTO;
import nomadmatch.model.Match;
import nomadmatch.model.Mensagem;
import nomadmatch.model.Utilizador;
import nomadmatch.repository.MatchRepository;
import nomadmatch.repository.MensagemRepository;
import nomadmatch.repository.UtilizadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MatchService implements ServicoBase<Match> {

    @Autowired
    private MatchRepository matchRepository;

    @Autowired
    private UtilizadorRepository utilizadorRepository;

    @Autowired
    private MensagemRepository  mensagemRepository;

    public List<Match> listarTodos() {
        return matchRepository.findAll();
    }

    // Nova função que prepara o objeto perfeito para o Frontend
    public MatchResponseDTO obterMatchesFormatadosParaFrontend(Long utilizadorId) {
        List<Match> todosOsMatches = matchRepository.findAll();
        List<Map<String, Object>> matchesFormatados = new ArrayList<>();

        for (Match m : todosOsMatches) {
            // Verifica se o utilizador logado pertence a este match
            if (m.getUtilizador_a_id().equals(utilizadorId) || m.getUtilizador_b_id().equals(utilizadorId)) {

                Map<String, Object> matchData = new HashMap<>();
                matchData.put("id", m.getId());

                // Descobre o ID da outra pessoa
                Long outroId = m.getUtilizador_a_id().equals(utilizadorId) ? m.getUtilizador_b_id() : m.getUtilizador_a_id();
                matchData.put("outro_id", outroId);

                // Vai à BD buscar os dados reais do perfil da outra pessoa
                Utilizador outroUtilizador = utilizadorRepository.findById(outroId).orElse(null);

                if (outroUtilizador != null) {
                    matchData.put("outro_nome", outroUtilizador.getNome()); // Pega o nome real da BD!
                    matchData.put("outro_foto", outroUtilizador.getFotos()); // Pega a foto real da BD se existir
                    matchData.put("outro_localizacao", outroUtilizador.getLocalizacao());
                } else {
                    matchData.put("outro_nome", "Utilizador Desconhecido");
                    matchData.put("outro_foto", null);
                    matchData.put("outro_localizacao", "N/A");
                }
                String ultimaMensagem = mensagemRepository.findTopByMatchIdOrderByIdDesc(m.getId())
                                .map(Mensagem::getConteudo)
                                        .orElse(null);

                matchData.put("ultima_mensagem", ultimaMensagem); // Fica pronto para quando fizeres o Chat

                matchesFormatados.add(matchData);
            }
        }

        return new MatchResponseDTO(utilizadorId, matchesFormatados);
    }

    public List<Match> matchesUtilizador(Long utilizadorId){
        return matchRepository.findAll().stream()
                .filter( m->
                        m.getUtilizador_a_id().equals(m.getUtilizador_b_id()) ||
                        m.getUtilizador_b_id().equals(m.getUtilizador_a_id()))
                .collect(Collectors.toList());
    }

    public Match buscarPorId(Long id) {
        return matchRepository.findById(id).orElseThrow();
    }


    public Match criarMatch(Match match) {
        return matchRepository.save(match);
    }

    public void apagar(Long id) {
        matchRepository.deleteById(id);
    }
}
