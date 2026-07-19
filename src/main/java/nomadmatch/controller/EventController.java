package nomadmatch.controller;

import nomadmatch.model.Event;
import nomadmatch.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;

    // GET /api/events
    @GetMapping
    public ResponseEntity<List<Event>> listar() {
        return ResponseEntity.ok(eventService.listarTodos());
    }

    // GET /api/events/1
    @GetMapping("/{id}")
    public ResponseEntity<Event> buscar(@PathVariable Integer id) {
        return ResponseEntity.ok(eventService.buscarPorId(id));
    }

    // GET /api/events/location/Lisboa
    @GetMapping("/location/{location}")
    public ResponseEntity<List<Event>> buscarPorLocalizacao(@PathVariable String location) {
        return ResponseEntity.ok(eventService.buscarPorLocalizacao(location));
    }

    // POST /api/events
    @PostMapping
    public ResponseEntity<Event> criar(@RequestBody Event event) {
        Event novo = eventService.guardar(event);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    // PUT /api/events/1
    @PutMapping("/{id}")
    public ResponseEntity<Event> atualizar(@PathVariable Integer id, @RequestBody Event event) {
        event.setIdevents(id);
        return ResponseEntity.ok(eventService.guardar(event));
    }

    // DELETE /api/events/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Integer id) {
        eventService.apagar(id);
        return ResponseEntity.noContent().build();
    }
}
