package nomadmatch.dto;

import java.util.List;
import java.util.Map;

public class MatchResponseDTO {

    private Long utilizador_id;
    private List<Map<String,Object>> matches;

    public MatchResponseDTO(Long utilizador_id, List<Map<String, Object>> matches) {
        this.utilizador_id = utilizador_id;
        this.matches = matches;
    }

    public Long getUtilizador_id() {
        return utilizador_id;
    }

    public void setUtilizador_id(Long utilizador_id) {
        this.utilizador_id = utilizador_id;
    }

    public List<Map<String, Object>> getMatches() {
        return matches;
    }

    public void setMatches(List<Map<String, Object>> matches) {
        this.matches = matches;
    }
}
