package nomadmatch.repository;

import nomadmatch.model.Mensagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MensagemRepository extends JpaRepository<Mensagem, Long> {

    List<Mensagem> findByMatchIdOrderByCreatedAtAsc(Long matchId);
    Optional<Mensagem> findTopByMatchIdOrderByIdDesc(Long matchId);
}
