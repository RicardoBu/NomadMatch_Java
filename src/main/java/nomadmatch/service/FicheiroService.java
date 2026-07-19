package nomadmatch.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class FicheiroService {

    private final Path directorioUpload;

    public FicheiroService(@Value("${upload.dir}") String uploadDir) throws IOException {
        this.directorioUpload = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(this.directorioUpload);
    }

    // Guarda o ficheiro em disco e devolve o nome gerado
    public String guardar(MultipartFile ficheiro) throws IOException {
        String nomeOriginal = ficheiro.getOriginalFilename();
        if (nomeOriginal == null || nomeOriginal.isBlank()) {
            throw new IllegalArgumentException("Nome do ficheiro inválido");
        }

        // Preserva a extensão original e usa UUID para evitar colisões
        String extensao = nomeOriginal.contains(".")
                ? nomeOriginal.substring(nomeOriginal.lastIndexOf('.'))
                : "";
        String nomeFinal = UUID.randomUUID() + extensao;

        Path destino = directorioUpload.resolve(nomeFinal).normalize();

        // Proteção contra path traversal
        if (!destino.startsWith(directorioUpload)) {
            throw new SecurityException("Caminho inválido: " + nomeFinal);
        }

        Files.copy(ficheiro.getInputStream(), destino, StandardCopyOption.REPLACE_EXISTING);
        return nomeFinal;
    }

    // Carrega o ficheiro como Resource para enviar na resposta HTTP
    public Resource carregar(String nomeFicheiro) throws MalformedURLException {
        Path caminho = directorioUpload.resolve(nomeFicheiro).normalize();

        // Proteção contra path traversal
        if (!caminho.startsWith(directorioUpload)) {
            throw new SecurityException("Caminho inválido: " + nomeFicheiro);
        }

        Resource recurso = new UrlResource(caminho.toUri());
        if (!recurso.exists() || !recurso.isReadable()) {
            throw new RuntimeException("Ficheiro não encontrado: " + nomeFicheiro);
        }
        return recurso;
    }

    // Lista todos os ficheiros no directório de upload
    public List<String> listar() throws IOException {
        try (Stream<Path> paths = Files.list(directorioUpload)) {
            return paths
                    .filter(Files::isRegularFile)
                    .map(p -> p.getFileName().toString())
                    .collect(Collectors.toList());
        }
    }

    // Elimina um ficheiro pelo nome
    public void apagar(String nomeFicheiro) throws IOException {
        Path caminho = directorioUpload.resolve(nomeFicheiro).normalize();

        if (!caminho.startsWith(directorioUpload)) {
            throw new SecurityException("Caminho inválido: " + nomeFicheiro);
        }

        Files.deleteIfExists(caminho);
    }
}
