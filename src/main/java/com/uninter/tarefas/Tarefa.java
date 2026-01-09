package com.uninter.tarefas;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import java.time.LocalDate;

@Entity // Diz para o Spring: "Isso é uma tabela no banco!"
@Data   // Diz para o Lombok: "Crie Getters, Setters e toString sozinho!"
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Cria o ID automático (1, 2, 3...)
    private Long id;

    private String nome;
    private LocalDate dataEntrega;
    private String responsavel;
    }