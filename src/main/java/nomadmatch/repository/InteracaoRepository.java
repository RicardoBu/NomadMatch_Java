package nomadmatch.repository;

import nomadmatch.model.Interacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

// usa-se uma interface do repositorio que extende o jpa
public interface InteracaoRepository extends JpaRepository<Interacao, Long> {

    void deleteByUtilizadorAIdOrUtilizadorBId(Long utilizadorAId, Long utilizadorBId);
}
