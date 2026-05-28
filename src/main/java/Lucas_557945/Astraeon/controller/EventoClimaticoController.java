package Lucas_557945.Astraeon.controller;


import Lucas_557945.Astraeon.entity.EventoClimatico;
import Lucas_557945.Astraeon.service.EventoClimaticoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos")

public class EventoClimaticoController {

    private final EventoClimaticoService service;

    public EventoClimaticoController(
            EventoClimaticoService service) {

        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<EventoClimatico>> listar() {

        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventoClimatico> buscar(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<EventoClimatico> salvar(
            @RequestBody EventoClimatico evento) {

        return ResponseEntity.status(201)
                .body(service.salvar(evento));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventoClimatico> atualizar(
            @PathVariable Long id,
            @RequestBody EventoClimatico evento) {

        return ResponseEntity.ok(
                service.atualizar(id, evento));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id) {

        service.deletar(id);

        return ResponseEntity.noContent().build();
    }
}