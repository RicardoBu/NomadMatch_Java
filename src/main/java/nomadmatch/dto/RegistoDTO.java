package nomadmatch.dto;

import nomadmatch.model.Genero;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


public class RegistoDTO {
        private String nome;
        private String email;
        private String password;
        private String hobbies;
        private String localizacao;
        private Short tempo_estadia;
        private String descricao;
        private List<MultipartFile> fotos;
        private Genero genero;
        private Genero generoDesejado;
        private String dataNascimento;
        private String securityQuestion;
        private String securityAnswer;

    public String getSecurityQuestion() {
        return securityQuestion;
    }

    public void setSecurityQuestion(String securityQuestion) {
        this.securityQuestion = securityQuestion;
    }

    public String getSecurityAnswer() {
        return securityAnswer;
    }

    public void setSecurityAnswer(String securityAnswer) {
        this.securityAnswer = securityAnswer;
    }

// Getters e Setters




    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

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

    public String getHobbies() {
        return hobbies;
    }

    public void setHobbies(String hobbies) {
        this.hobbies = hobbies;
    }

    public List<MultipartFile> getFotos() {
        return fotos;
    }

    public void setFotos(List<MultipartFile> fotos) {
        this.fotos = fotos;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }



    public Short getTempo_estadia() {
        return tempo_estadia;
    }

    public void setTempo_estadia(Short tempo_estadia) {
        this.tempo_estadia = tempo_estadia;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }




}

