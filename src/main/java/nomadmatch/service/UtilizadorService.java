package nomadmatch.service;

import nomadmatch.dto.RegistoDTO;
import nomadmatch.model.Utilizador;
import nomadmatch.repository.UtilizadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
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
public class UtilizadorService implements UserDetailsService {

    @Autowired
    private UtilizadorRepository utilizadorRepository;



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
        return utilizadorRepository.buscarPerfisDisponiveis(meuId);
    }

    public Utilizador buscarPorId(Long id) {
        return utilizadorRepository.findById(id).orElseThrow();
    }

    public Utilizador buscarPorEmail(String email) {
        return utilizadorRepository.findByEmail(email).orElseThrow();
    }

    // 1. NOVO MÉTODO: Dedicado a tratar o DTO vindo do React
    public Utilizador registar(RegistoDTO dto) {

        // DECLARAÇÃO DA VARIÁVEL COM O CAMINHO DA PASTA (Fica aqui guardada!)
        String DIRETORIO_FOTOS = "C:/Users/Ricardo/Projects/nomadmatch/nomadmatchproject/public/storage/fotos/";
        Utilizador utilizador = new Utilizador();

        // Transferir os dados do DTO para a Entidade de Base de Dados
        utilizador.setNome(dto.getNome());
        utilizador.setEmail(dto.getEmail());
        utilizador.setPassword(dto.getPassword()); // Nota: se não encriptares a password no Controller, deves fazê-lo aqui com o BCrypt!
        // 3. Corrigir Hobbies: Converte a String do DTO numa List<String> para o Modelo
        if (dto.getHobbies() != null && !dto.getHobbies().isBlank()) {
            List<String> listaHobbies = Arrays.stream(dto.getHobbies().split(","))
                    .map(String::trim)
                    .toList();
            utilizador.setHobbies(listaHobbies);
        }
        utilizador.setLocalizacao(dto.getLocalizacao());
        utilizador.setTempoEstadia(dto.getTempo_estadia());
        utilizador.setDescricao(dto.getDescricao());

        // 2. Encriptar a password obrigatoriamente para o Spring Security conseguir validar no login
        utilizador.setPassword(passwordEncoder.encode(dto.getPassword()));

        List<String> caminhosFicheiros = new ArrayList<>();
        if (dto.getFotos() != null && !dto.getFotos().isEmpty()) {

            // Cria a pasta no disco caso ela ainda não exista
            File pasta = new File(DIRETORIO_FOTOS);
            if (!pasta.exists()) {
                pasta.mkdirs();
            }

            for (MultipartFile foto : dto.getFotos()) {
                if (!foto.isEmpty()) {
                    try {
                        // Evita ficheiros com nomes duplicados usando um UUID aleatório
                        String nomeOriginal = foto.getOriginalFilename();
                        String extensao = nomeOriginal != null ? nomeOriginal.substring(nomeOriginal.lastIndexOf(".")) : ".png";
                        String nomeUnico = UUID.randomUUID().toString() + extensao;

                        // Grava o ficheiro binário na pasta pública
                        Path caminhoCompleto = Paths.get(DIRETORIO_FOTOS + nomeUnico);
                        Files.write(caminhoCompleto, foto.getBytes());

                        // Guarda a URI que o React vai usar para renderizar as tags <img src="..." />
                        caminhosFicheiros.add("/storage/fotos/" + nomeUnico);

                    } catch (IOException e) {
                        throw new RuntimeException("Erro ao processar e salvar o upload da imagem.", e);
                    }
                }
            }
        }

        // Passa a lista de Strings (caminhos) para o setter correto do teu modelo
        utilizador.setCaminhosFotos(caminhosFicheiros);


        return utilizadorRepository.save(utilizador);
    }

    public Utilizador guardar(Utilizador utilizador) {
        return utilizadorRepository.save(utilizador);
    }

    public void apagar(Long id) {
        utilizadorRepository.deleteById(id);
    }
}
