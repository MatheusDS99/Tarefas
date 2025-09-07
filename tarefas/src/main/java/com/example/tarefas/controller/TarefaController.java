package com.example.tarefas.controller;

import com.example.tarefas.model.Tarefa;
import com.example.tarefas.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService service;

    
    @GetMapping
    public List<Tarefa> listarTarefas() {
        return service.listarTarefas();
    }

    
    @GetMapping("/{id}")
    public Tarefa buscarTarefa(@PathVariable("id") Long id) {
        return service.buscarPorId(id);
    }

    
    @PostMapping
    public Tarefa criarTarefa(@RequestBody Tarefa tarefa) {
        return service.criarTarefa(tarefa);
    }

  
    @PutMapping("/{id}")
    public Tarefa atualizarTarefa(
            @PathVariable("id") Long id,           
            @RequestBody Tarefa tarefaAtualizada) {
        return service.atualizarTarefa(id, tarefaAtualizada);
    }

   
    @DeleteMapping("/{id}")
    public void deletarTarefa(@PathVariable("id") Long id) {
        service.removerTarefa(id);
    }
}
