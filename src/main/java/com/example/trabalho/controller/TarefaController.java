package com.example.trabalho.controller;

import com.example.trabalho.model.Tarefa;
import com.example.trabalho.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaRepository tarefaRepository;


    @GetMapping
    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

   
    @PostMapping
    public Tarefa cadastrar(@RequestBody Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        Optional<Tarefa> tarefaOptional = tarefaRepository.findById(id);

        if (!tarefaOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        Tarefa tarefa = tarefaOptional.get();
        tarefa.setDescricao(tarefaAtualizada.getDescricao());
        tarefa.setResponsavel(tarefaAtualizada.getResponsavel());
        tarefa.setDataEntrega(tarefaAtualizada.getDataEntrega());

        tarefaRepository.save(tarefa);
        return ResponseEntity.ok(tarefa);
    }

 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!tarefaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        tarefaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
