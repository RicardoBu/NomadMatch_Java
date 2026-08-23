package nomadmatch.model;

import jakarta.persistence.*;
import nomadmatch.config.ListStringConverter;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "utilizadores")
public class Utilizador extends BaseEntity {

    private String nome;
    private String email;
    private String password;
    private String dataNascimento;

    @Enumerated(EnumType.STRING)
    @Column(name="genero")
    private Genero genero;


    @Enumerated(EnumType.STRING)
    @Column(name="genero_desejado")
    private Genero generoDesejado;

    @Convert( converter = ListStringConverter.class)
    private List<String> hobbies;


    @Convert(converter = ListStringConverter.class)
    private List<String> fotos;

    private String localizacao;

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    @Column(name = "tempo_estadia")
    private Short tempoEstadia;

    private String descricao;

    public List<String> getCaminhosFotos() {
        return fotos;
    }

    public void setCaminhosFotos(List<String> caminhosFotos) {
        this.fotos = caminhosFotos;
    }












    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public List<String> getFotos() {
        return fotos;
    }

    public void setFotos(List<String> fotos) {
        this.fotos = fotos;
    }

    public List<String> getHobbies() {
        return hobbies;
    }

    public void setHobbies(List<String> hobbies) {
        this.hobbies = hobbies;
    }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public Short getTempoEstadia() { return tempoEstadia; }
    public void setTempoEstadia(Short tempoEstadia) { this.tempoEstadia = tempoEstadia; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public Genero getGeneroDesejado() {
        return generoDesejado;
    }

    public void setGeneroDesejado(Genero generoDesejado) {
        this.generoDesejado = generoDesejado;
    }
}
