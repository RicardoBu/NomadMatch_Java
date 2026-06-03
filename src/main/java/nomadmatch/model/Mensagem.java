package nomadmatch.model;

import jakarta.persistence.*;

@Entity
@Table(name = "mensagens")
public class Mensagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer matchId;
    private Integer remetente_id;
    private String conteudo;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getMatchId() { return matchId; }
    public void setMatchId(Integer matchId) { this.matchId = matchId; }

    public Integer getRemetente_id() { return remetente_id; }
    public void setRemetente_id(Integer remetente_id) { this.remetente_id = remetente_id; }

    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }
}
