package nomadmatch.controller;

import nomadmatch.model.Interacao;
import nomadmatch.service.InteracaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/interacao")
public class InteracaoController {

    @Autowired
    private InteracaoService interacaoService;

    // GET /api/likes → buscar todos os likes
    @GetMapping
    public ResponseEntity<List<Interacao>> listarLikes() {
        return ResponseEntity.ok(interacaoService.listarTodos());
    }

    // GET /api/likes/1 → buscar like por id
    @GetMapping("/{id}")
    public ResponseEntity<Interacao> buscarLike(@PathVariable Long id) {
        return ResponseEntity.ok(interacaoService.buscarPorId(id));
    }

    // POST /api/likes → criar like (React envia JSON no body)
    @PostMapping
    public ResponseEntity<Interacao> adicionarLike(@RequestBody Interacao interacao) {
        Interacao novo = interacaoService.adicionarLike(interacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    // DELETE /api/likes/1 → apagar like por id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagarLike(@PathVariable Long id) {
        interacaoService.apagar(id);
        return ResponseEntity.noContent().build();
    }
}
