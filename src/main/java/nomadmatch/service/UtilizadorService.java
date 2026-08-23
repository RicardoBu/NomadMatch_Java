package nomadmatch.service;

import nomadmatch.dto.RegistoDTO;
import nomadmatch.model.Utilizador;
import nomadmatch.repository.InteracaoRepository;
import nomadmatch.repository.UtilizadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class UtilizadorService implements UserDetailsService {

    @Autowired
    private UtilizadorRepository utilizadorRepository;

    @Autowired
    private FotoService fotoservice;

    @Autowired
    private InteracaoRepository interacaoRepository;


    @Autowired
    private PasswordEncoder passwordEncoder; // Garante que encriptas a password antes de salvar na BD!

    // Usado pelo Spring Security para carregar o utilizador pelo email
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Utilizador utilizador = utilizadorRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utilizador não encontrado: " + email));
        return User.withUsername(utilizador.getEmail())
                .password(utilizador.getPassword())
                .roles("USER")
                .build();
    }

    public List<Utilizador> listarTodos() {
        return utilizadorRepository.findAll();
    }

    public List<Utilizador> listarPerfisDisponiveis(Long meuId){
        Utilizador meuPerfil = utilizadorRepository.findById(meuId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return utilizadorRepository.buscarPerfisDisponiveis(
                meuId,
                meuPerfil.getGenero(),
                meuPerfil.getGeneroDesejado());
    }

    public Utilizador buscarPorId(Long id) {
        return utilizadorRepository.findById(id).orElseThrow();
    }

    public Utilizador buscarPorEmail(String email) {
        return utilizadorRepository.findByEmail(email).orElseThrow();
    }

    // 1. NOVO MÉTODO: Dedicado a tratar o DTO vindo do React
    public Utilizador registar(RegistoDTO dto) {



        Utilizador utilizador = new Utilizador();

        // Transferir os dados do DTO para a Entidade de Base de Dados
        utilizador.setNome(dto.getNome());
        utilizador.setEmail(dto.getEmail());
        utilizador.setPassword(dto.getPassword());

        // 2. Encriptar a password obrigatoriamente para o Spring Security conseguir validar no login
        utilizador.setPassword(passwordEncoder.encode(dto.getPassword()));
        utilizador.setDataNascimento(dto.getDataNascimento());// Nota: se não encriptares a password no Controller, deves fazê-lo aqui com o BCrypt!
        utilizador.setGenero(dto.getGenero());
        utilizador.setGeneroDesejado(dto.getGeneroDesejado());
        // 3. Corrigir Hobbies: Converte a String do DTO numa List<String> para o Modelo
        if (dto.getHobbies() != null && !dto.getHobbies().isBlank()) {
            List<String> listaHobbies = Arrays.stream(dto.getHobbies().split(","))
                    .map(String::trim)
                    .toList();
            utilizador.setHobbies(listaHobbies);
        }

        if (dto.getFotos() != null && !dto.getFotos().isEmpty()) {

            // Exemplo dentro do teu UtilizadorService:
            List<String> urlsFotos = new ArrayList<>();

            for (MultipartFile foto : dto.getFotos()) {
                if (!foto.isEmpty()) {
                    String urlCloudinary = fotoservice.carregarFoto(foto);
                    urlsFotos.add(urlCloudinary);
                }
            }

// Guarda a lista de URLs (ex: https://res.cloudinary.com/...) na Entidade do Utilizador!
            utilizador.setFotos(urlsFotos);
        }
        utilizador.setLocalizacao(dto.getLocalizacao());
        utilizador.setTempoEstadia(dto.getTempo_estadia());
        utilizador.setDescricao(dto.getDescricao());










        return utilizadorRepository.save(utilizador);
    }



    public Utilizador guardar(Utilizador utilizador) {
        return utilizadorRepository.save(utilizador);
    }

    public Utilizador actualizar(String email, RegistoDTO dto) {

        Utilizador utilizador = utilizadorRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilizador nao encontrado: " + email));
        // 2. Atualiza apenas os campos normais preenchidos no formulário
        if (dto.getNome() != null && !dto.getNome().isBlank()) {
            utilizador.setNome(dto.getNome());
        }

        if (dto.getLocalizacao() != null && !dto.getLocalizacao().isBlank()) {
            utilizador.setLocalizacao(dto.getLocalizacao());
        }

        if (dto.getTempo_estadia() != null) {
            utilizador.setTempoEstadia(dto.getTempo_estadia());
        }

        if (dto.getDescricao() != null) {
            utilizador.setDescricao(dto.getDescricao());
        }

        // 3. Atualiza Hobbies (se foram enviados)
        if (dto.getHobbies() != null && !dto.getHobbies().isBlank()) {
            List<String> listaHobbies = Arrays.stream(dto.getHobbies().split(","))
                    .map(String::trim)
                    .toList();
            utilizador.setHobbies(listaHobbies);
        }

        // 4. Atualiza Fotos via Cloudinary (apenas se tiver enviado ficheiros novos)
        if (dto.getFotos() != null && !dto.getFotos().isEmpty()) {
            List<String> urlsFotos = new ArrayList<>();
            for (MultipartFile foto : dto.getFotos()) {
                if (!foto.isEmpty()) {
                    String url = fotoservice.carregarFoto(foto);
                    urlsFotos.add(url);
                }
            }
            if (!urlsFotos.isEmpty()) {
                utilizador.setFotos(urlsFotos);
            }
        }

        // 5. Atualiza Password (APENAS se o utilizador tiver escrito uma nova password)
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            utilizador.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        // 6. Guarda e devolve o utilizador atualizado!
        // (Podes usar utilizadorRepository.save(utilizador) ou o teu método guardar(utilizador))
        return utilizadorRepository.save(utilizador);
    }



    public void apagar(Long id) {

        interacaoRepository.apagarTodasInteracoesDoUtilizador( id);
        utilizadorRepository.deleteById(id);
    }
}
