package org.example.todolist.Controller;


import jakarta.validation.Valid;
import org.example.todolist.dto.TarefaDTO;

import org.example.todolist.repository.TarefaRepository;
import org.example.todolist.service.TarefaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("tarefa")
public class TarefaController {

    private TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @PostMapping
    public ResponseEntity<?> criarTarefa(@Valid @RequestBody TarefaDTO dto){
        tarefaService.criarTarefa(dto);
        return ResponseEntity.ok("Tarefa criada com sucesso!");
    }


}
