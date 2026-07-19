package nomadmatch.controller;

import nomadmatch.service.FicheiroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ficheiros")
public class FicheiroController {

    @Autowired
    private FicheiroService ficheiroService;

    // POST /api/ficheiros/upload
    // Body: multipart/form-data com campo "ficheiro"
    @PostMapping("/upload")
    public ResponseEntity<Map<String, String>> upload(@RequestParam("ficheiro") MultipartFile ficheiro) {
        try {
            String nomeFinal = ficheiroService.guardar(ficheiro);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of(
                            "nome", nomeFinal,
                            "tamanho", ficheiro.getSize() + " bytes",
                            "tipo", ficheiro.getContentType() != null ? ficheiro.getContentType() : "desconhecido"
                    ));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("erro", e.getMessage()));
        }
    }

    // GET /api/ficheiros/download/{nome}
    @GetMapping("/download/{nome}")
    public ResponseEntity<Resource> download(@PathVariable String nome) {
        try {
            Resource recurso = ficheiroService.carregar(nome);
            String contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + recurso.getFilename() + "\"")
                    .body(recurso);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/ficheiros
    @GetMapping
    public ResponseEntity<List<String>> listar() {
        try {
            return ResponseEntity.ok(ficheiroService.listar());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // DELETE /api/ficheiros/{nome}
    @DeleteMapping("/{nome}")
    public ResponseEntity<Void> apagar(@PathVariable String nome) {
        try {
            ficheiroService.apagar(nome);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
