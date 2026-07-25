package nomadmatch.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class FotoService {

    @Autowired
    private Cloudinary cloudinary;

    public String carregarFoto(MultipartFile ficheiro) {
        try {
            // Faz o upload do ficheiro e guarda na pasta "nomadmatch" dentro do Cloudinary
            Map uploadResult = cloudinary.uploader().upload(ficheiro.getBytes(),
                    ObjectUtils.asMap("folder", "nomadmatch"));

            // Retorna a URL segura (https://...) da imagem
            return uploadResult.get("secure_url").toString();
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar a imagem para o Cloudinary", e);
        }
    }
}
