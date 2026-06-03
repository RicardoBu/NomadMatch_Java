package nomadmatch.model;

import jakarta.persistence.*;

@Entity
@Table(name = "matches")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer utilizador_a_id;
    private Integer utilizador_b_id;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getUtilizador_a_id() { return utilizador_a_id; }
    public void setUtilizador_a_id(Integer utilizador_a_id) { this.utilizador_a_id = utilizador_a_id; }

    public Integer getUtilizador_b_id() { return utilizador_b_id; }
    public void setUtilizador_b_id(Integer utilizador_b_id) { this.utilizador_b_id = utilizador_b_id; }
}
