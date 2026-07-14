package nomadmatch.model;

import jakarta.persistence.*;

@Entity
@Table(name = "interacoes")
public class Interacao extends RelacaoEntreUtilizadores {

    @Enumerated(EnumType.STRING)
    @Column(name="tipo", nullable = false)
    private TipoInteracao tipo;

    public TipoInteracao getTipo() {
        return tipo;
    }

    public void setTipo(TipoInteracao tipo) {
        this.tipo = tipo;
    }
}
