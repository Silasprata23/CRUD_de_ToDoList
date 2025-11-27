package org.example.todolist.service;

import org.example.todolist.dto.TarefaDTO;
import org.example.todolist.entities.Status;
import org.example.todolist.entities.Tarefa;
import org.example.todolist.repository.TarefaRepository;
import org.springframework.stereotype.Service;

@Service
public class TarefaService {

    public final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public  void criarTarefa(TarefaDTO dto){

        Tarefa task = new Tarefa(dto.getNome(),dto.getDescricao(), Status.PENDETE);
        tarefaRepository.save(task);

    }
}