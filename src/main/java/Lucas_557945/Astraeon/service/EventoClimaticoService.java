package Lucas_557945.Astraeon.service;


import Lucas_557945.Astraeon.entity.EventoClimatico;
import Lucas_557945.Astraeon.repository.EventoClimaticoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventoClimaticoService {

    private final EventoClimaticoRepository repository;

    public EventoClimaticoService(
            EventoClimaticoRepository repository) {

        this.repository = repository;
    }

    public List<EventoClimatico> listar() {
        return repository.findAll();
    }

    public EventoClimatico buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow();
    }

    public EventoClimatico salvar(
            EventoClimatico evento) {

        if(evento.getAlturaOndas() > 4) {
            evento.setRisco("CRITICO");
        } else {
            evento.setRisco("MODERADO");
        }

        return repository.save(evento);
    }

    public EventoClimatico atualizar(
            Long id,
            EventoClimatico evento) {

        EventoClimatico existente = buscarPorId(id);

        existente.setTipoEvento(evento.getTipoEvento());
        existente.setSeveridade(evento.getSeveridade());

        return repository.save(existente);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}