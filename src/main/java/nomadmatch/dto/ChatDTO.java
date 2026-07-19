package nomadmatch.dto;

import nomadmatch.model.Mensagem;

import java.util.List;

public class ChatDTO {

    private OutroUtilizadorDTO outro;
    private Long utilizador_id;
    private List<Mensagem> mensagens;

    public ChatDTO(OutroUtilizadorDTO outro, Long utilizador_id, List<Mensagem> mensagens) {
        this.outro = outro;
        this.utilizador_id = utilizador_id;
        this.mensagens = mensagens;
    }

    public OutroUtilizadorDTO getOutro() {
        return outro;
    }

    public void setOutro(OutroUtilizadorDTO outro) {
        this.outro = outro;
    }

    public Long getUtilizador_id() {
        return utilizador_id;
    }

    public void setUtilizador_id(Long utilizador_id) {
        this.utilizador_id = utilizador_id;
    }

    public List<Mensagem> getMensagens() {
        return mensagens;
    }

    public void setMensagens(List<Mensagem> mensagens) {
        this.mensagens = mensagens;
    }
}
