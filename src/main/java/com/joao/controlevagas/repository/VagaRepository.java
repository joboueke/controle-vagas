package com.joao.controlevagas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.joao.controlevagas.model.Vaga;

public interface VagaRepository extends JpaRepository<Vaga, Long> {
}