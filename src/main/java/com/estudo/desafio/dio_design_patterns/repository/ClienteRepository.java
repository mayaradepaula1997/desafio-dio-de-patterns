package com.estudo.desafio.dio_design_patterns.repository;

import com.estudo.desafio.dio_design_patterns.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ClienteRepository  extends JpaRepository<Cliente, Long> {
}
