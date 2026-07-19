package nomadmatch.service;

import nomadmatch.model.Mensagem;
import nomadmatch.repository.MensagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MensagemService implements ServicoBase<Mensagem> {

    @Autowired
    private MensagemRepository mensagemRepository;

    public List<Mensagem> listarTodos() {
        return mensagemRepository.findAll();
    }

    public Mensagem buscarPorId(Long id) {
        return mensagemRepository.findById(id).orElseThrow();
    }

    public List<Mensagem> buscarPorMatch(Long matchId) {
        return mensagemRepository.findByMatchIdOrderByCreatedAtAsc(matchId);
    }

    public Mensagem enviarMensagem(Mensagem mensagem) {
        return mensagemRepository.save(mensagem);
    }

    public void apagar(Long id) {
        mensagemRepository.deleteById(id);
    }
}
