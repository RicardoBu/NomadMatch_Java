package nomadmatch.dto;

public class OutroUtilizadorDTO {

    private Long id;
    private String nome;
    private String foto;
    private String localizacao;

    public OutroUtilizadorDTO(Long id, String nome, String foto, String localizacao) {
        this.id = id;
        this.nome = nome;
        this.foto = foto;
        this.localizacao = localizacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }
}
