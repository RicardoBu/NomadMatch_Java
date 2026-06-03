package nomadmatch.service;

import nomadmatch.model.Like;
import nomadmatch.repository.LikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LikeService {

    // importa-se o repositorio aqui no serviço e usa-se o metodo save do spring
    @Autowired
    private LikeRepository likeRepository;

    public Like adicionarLike(Like like) {
        return likeRepository.save(like);
    }
}
