package com.joao.controlevagas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.joao.controlevagas.model.Vaga;
import com.joao.controlevagas.service.VagaService;

@RestController
@RequestMapping("/vagas")
public class VagaController {

    private final VagaService vagaService;

    public VagaController(VagaService vagaService) {
        this.vagaService = vagaService;
    }

    // Criar uma vaga
    @PostMapping
    public Vaga criarVaga(@RequestBody Vaga vaga) {
        return vagaService.salvar(vaga);
    }

    // Listar todas as vagas
    @GetMapping
    public List<Vaga> listarVagas() {
        return vagaService.listarTodas();
    }
    
    @GetMapping("/{id}")
    public Vaga buscarVagaPorId(@PathVariable Long id) {
        return vagaService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletarVaga(@PathVariable Long id) {
        vagaService.deletar(id);
    }
    
    @PutMapping("/{id}")
    public Vaga atualizarVaga(@PathVariable Long id,
                               @RequestBody Vaga vaga) {
        return vagaService.atualizar(id, vaga);
    }
}
