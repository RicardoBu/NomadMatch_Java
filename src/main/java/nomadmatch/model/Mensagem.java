package nomadmatch.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mensagens")
public class Mensagem extends BaseEntity {


    private Long matchId;
    private Long remetente_id;
    private String conteudo;


    public Long getMatchId() { return matchId; }
    public void setMatchId(Long matchId) { this.matchId = matchId; }

    public Long getRemetente_id() { return remetente_id; }
    public void setRemetente_id(Long remetente_id) { this.remetente_id = remetente_id; }

    public String getConteudo() { return conteudo; }
    public void setConteudo(String conteudo) { this.conteudo = conteudo; }


}
