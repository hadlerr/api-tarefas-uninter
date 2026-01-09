package com.uninter.tarefas;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    // É isso! Não precisa escrever nada aqui dentro.
    // Ao estender JpaRepository, você ganha de presente:
    // .save(), .findAll(), .findById(), .deleteById() ... tudo pronto!
}
