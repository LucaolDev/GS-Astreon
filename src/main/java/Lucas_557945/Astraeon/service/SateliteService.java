package Lucas_557945.Astraeon.service;


import Lucas_557945.Astraeon.entity.Satelite;
import Lucas_557945.Astraeon.repository.SateliteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SateliteService {

    private final SateliteRepository repository;

    public SateliteService(SateliteRepository repository) {
        this.repository = repository;
    }

    public List<Satelite> listar() {
        return repository.findAll();
    }

    public Satelite buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow();
    }

    public Satelite salvar(Satelite satelite) {
        return repository.save(satelite);
    }

    public Satelite atualizar(Long id, Satelite satelite) {

        Satelite existente = buscarPorId(id);

        existente.setNome(satelite.getNome());
        existente.setStatus(satelite.getStatus());
        existente.setAltitude(satelite.getAltitude());
        existente.setTipo(satelite.getTipo());

        return repository.save(existente);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}