package ec.edu.espe.gualotuna_examen3p.controller;

import ec.edu.espe.gualotuna_examen3p.model.Cliente;
import ec.edu.espe.gualotuna_examen3p.repository.ClienteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteRepository repo;
    public ClienteController(ClienteRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Cliente> getAll() { return repo.findAll(); }

    @PostMapping
    public Cliente create(@RequestBody Cliente c) { return repo.save(c); }

    @PutMapping("/{id}")
    public Cliente update(@PathVariable Long id, @RequestBody Cliente c) {
        c.setId(id);
        return repo.save(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
