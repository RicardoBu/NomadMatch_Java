package nomadmatch.service;

import nomadmatch.exception.NotFoundException;
import nomadmatch.model.Interacao;
import nomadmatch.model.Match;
import nomadmatch.repository.InteracaoRepository;
import nomadmatch.repository.MatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InteracaoService implements ServicoBase<Interacao> {

    @Autowired
    private InteracaoRepository interacaoRepository;

    @Autowired
    private MatchRepository matchRepository;

    public List<Interacao> listarTodos() {
        return interacaoRepository.findAll();
    }

    public Interacao buscarPorId(Long id) {

        return interacaoRepository.findById(id).orElseThrow(() ->new NotFoundException("Like", id));
    }

    public Interacao adicionarLike(Interacao interacao) {
        Interacao novoInteracao = interacaoRepository.save(interacao);
        System.out.println("Like: " + interacao);
        System.out.println("Novo Like: " + novoInteracao);

        boolean mutuoLike = interacaoRepository.findAll().stream()
                .anyMatch( l -> l.getUtilizador_a_id().equals(interacao.getUtilizador_b_id()) &&
                        l.getUtilizador_b_id().equals(interacao.getUtilizador_a_id()));



        if(mutuoLike){
            Match match = new  Match();
            match.setUtilizador_a_id(interacao.getUtilizador_a_id());
            match.setUtilizador_b_id(interacao.getUtilizador_b_id());
            matchRepository.save(match);


        }
        return novoInteracao;

        //return likeRepository.save(like);
    }

    public void apagar(Long id) {
        interacaoRepository.deleteById(id);
    }
}
