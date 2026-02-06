package ec.edu.espe.gualotuna_examen3p_plan.controller;




import ec.edu.espe.gualotuna_examen3p_plan.model.PlanSeguro;
import ec.edu.espe.gualotuna_examen3p_plan.repository.PlanSeguroRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/planes")
public class PlanSeguroController {

    private final PlanSeguroRepository repo;

    public PlanSeguroController(PlanSeguroRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<PlanSeguro> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public PlanSeguro create(@RequestBody PlanSeguro plan) {
        return repo.save(plan);
    }

    @PutMapping("/{id}")
    public PlanSeguro update(@PathVariable Long id, @RequestBody PlanSeguro plan) {
        plan.setId(id);
        return repo.save(plan);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
