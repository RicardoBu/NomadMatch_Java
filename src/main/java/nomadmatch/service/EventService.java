package nomadmatch.service;

import nomadmatch.model.Event;
import nomadmatch.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    public List<Event> listarTodos() {
        return eventRepository.findAll();
    }

    public Event buscarPorId(Integer id) {
        return eventRepository.findById(id).orElseThrow();
    }

    public List<Event> buscarPorLocalizacao(String location) {
        return eventRepository.findByLocation(location);
    }

    public List<String> localizacoesDisponiveis() {
        return eventRepository.findAll().stream()
                .map(Event::getLocation)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    public Event guardar(Event event) {
        return eventRepository.save(event);
    }

    public void apagar(Integer id) {
        eventRepository.deleteById(id);
    }
}
