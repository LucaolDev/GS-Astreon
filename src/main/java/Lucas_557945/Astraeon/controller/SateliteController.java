package Lucas_557945.Astraeon.controller;


import Lucas_557945.Astraeon.entity.Satelite;
import Lucas_557945.Astraeon.service.SateliteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/satelites")

public class SateliteController {

    private final SateliteService service;

    public SateliteController(SateliteService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Satelite>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Satelite> buscar(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Satelite> salvar(
            @RequestBody Satelite satelite) {

        return ResponseEntity.status(201)
                .body(service.salvar(satelite));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Satelite> atualizar(
            @PathVariable Long id,
            @RequestBody Satelite satelite) {

        return ResponseEntity.ok(
                service.atualizar(id, satelite));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id) {

        service.deletar(id);

        return ResponseEntity.noContent().build();
    }
}