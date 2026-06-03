package nomadmatch.repository;

import nomadmatch.model.Like;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

// usa-se uma interface do repositorio que extende o jpa
public interface LikeRepository extends JpaRepository<Like, Integer> {
}
