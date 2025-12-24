package com.joao.controlevagas.service;

import java.util.List;

import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


import org.springframework.stereotype.Service;

import com.joao.controlevagas.model.Vaga;
import com.joao.controlevagas.repository.VagaRepository;

@Service
public class VagaService {
	// final para garantir segurança
    private final VagaRepository vagaRepository;

    public VagaService(VagaRepository vagaRepository) {
        this.vagaRepository = vagaRepository;
    }

    // Salvar uma vaga
    public Vaga salvar(Vaga vaga) {
        // regra simples de negócio
        if (vaga.getStatus() == null || vaga.getStatus().isBlank()) {
            vaga.setStatus("Candidatado");
        }
        return vagaRepository.save(vaga);
    }

    // Listar todas as vagas
    public List<Vaga> listarTodas() {
        return vagaRepository.findAll();
    }
    
    public Vaga buscarPorId(Long id) {
        return vagaRepository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Vaga com id " + id + " não encontrada"
                    )
                );
    }

    public void deletar(Long id) {

        if (!vagaRepository.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Vaga com id " + id + " não encontrada"
            );
        }

        vagaRepository.deleteById(id);
    }
    
    public Vaga atualizar(Long id, Vaga vagaAtualizada) {

        Vaga vagaExistente = vagaRepository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Vaga com id " + id + " não encontrada"
                    )
                );

        vagaExistente.setEmpresa(vagaAtualizada.getEmpresa());
        vagaExistente.setCargo(vagaAtualizada.getCargo());
        vagaExistente.setStatus(vagaAtualizada.getStatus());
        vagaExistente.setObservacoes(vagaAtualizada.getObservacoes());

        return vagaRepository.save(vagaExistente);
    }
}

