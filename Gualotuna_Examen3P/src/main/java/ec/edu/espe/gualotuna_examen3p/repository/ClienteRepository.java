package ec.edu.espe.gualotuna_examen3p.repository;

import ec.edu.espe.gualotuna_examen3p.model.Cliente;


import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {}
