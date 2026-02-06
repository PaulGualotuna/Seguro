package ec.edu.espe.gualotuna_examen3p_poliza.controller;



import ec.edu.espe.gualotuna_examen3p_poliza.model.Poliza;
import ec.edu.espe.gualotuna_examen3p_poliza.repository.PolizaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/polizas")
public class PolizaController {

    private final PolizaRepository repo;

    public PolizaController(PolizaRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Poliza> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Poliza create(@RequestBody Poliza poliza) {
        return repo.save(poliza);
    }

    @PutMapping("/{id}")
    public Poliza update(@PathVariable Long id, @RequestBody Poliza poliza) {
        poliza.setId(id);
        return repo.save(poliza);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
