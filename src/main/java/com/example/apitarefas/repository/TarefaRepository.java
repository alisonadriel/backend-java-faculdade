package com.example.apitarefas.repository;

import com.example.apitarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    
    List<Tarefa> findByResponsavel(String responsavel);
    
    List<Tarefa> findByNomeContainingIgnoreCase(String nome);
    
    List<Tarefa> findByDataEntrega(java.time.LocalDate dataEntrega);
}
