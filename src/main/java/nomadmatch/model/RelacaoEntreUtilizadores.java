package nomadmatch.model;

import jakarta.persistence.MappedSuperclass;

@MappedSuperclass

public abstract  class RelacaoEntreUtilizadores extends BaseEntity {

    private Long utilizador_a_id;
    private Long utilizador_b_id;

    public Long getUtilizador_a_id() {
        return utilizador_a_id;
    }

    public void setUtilizador_a_id(Long utilizador_a_id) {
        this.utilizador_a_id = utilizador_a_id;
    }

    public Long getUtilizador_b_id() {
        return utilizador_b_id;
    }

    public void setUtilizador_b_id(Long utilizador_b_id) {
        this.utilizador_b_id = utilizador_b_id;
    }

}
