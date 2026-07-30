package nomadmatch.repository;

import nomadmatch.model.Genero;
import nomadmatch.model.Utilizador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UtilizadorRepository extends JpaRepository<Utilizador, Long> {

    Optional<Utilizador> findByEmail(String email);

    @Query( "SELECT u FROM Utilizador u WHERE u.id <> :meuId " +
            "AND u.id NOT IN (SELECT i.utilizador_b_id FROM Interacao i WHERE i.utilizador_a_id = :meuId) "+
            "AND u.genero = :meuGeneroDesejado " +
              "AND  u.generoDesejado = :meuGenero")
    List<Utilizador> buscarPerfisDisponiveis(
            @Param("meuId") Long meuId,
            @Param("meuGenero") Genero meuGenero,
            @Param("meuGeneroDesejado") Genero meuGeneroDesejado);
}
