package nomadmatch.controller;

import nomadmatch.model.Like;
import nomadmatch.service.LikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/likes")
public class LikeController {

    @Autowired
    private LikeService likeService;

    @PostMapping
    public ResponseEntity<Like> adicionarLike(@RequestBody Like like) {
        Like novo = likeService.adicionarLike(like);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }
}
