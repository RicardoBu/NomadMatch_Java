package nomadmatch.service;

import java.util.List;

public interface ServicoBase<T> {

    List<T> listarTodos();
    T buscarPorId(Long id);
    void apagar(Long id);
}
