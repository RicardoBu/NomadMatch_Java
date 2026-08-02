package nomadmatch.repository;

import nomadmatch.model.Interacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository

// usa-se uma interface do repositorio que extende o jpa
public interface InteracaoRepository extends JpaRepository<Interacao, Long> {

    @Modifying
    @Query("DELETE FROM Interacao i WHERE i.utilizador_a_id = :id OR i.utilizador_b_id = :id")
    void apagarTodasInteracoesDoUtilizador(@Param("id") Long id);
}
