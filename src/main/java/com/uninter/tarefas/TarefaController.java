package com.uninter.tarefas;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController              // Diz ao Spring: "Esta classe controla os endpoints da API"
@RequestMapping("/tarefas")  // Todos os endereços vão começar com http://localhost:8080/tarefas
public class TarefaController {

    @Autowired // Injeção de Dependência: O Spring traz o Repository pronto pra gente usar aqui
    private TarefaRepository repository;

    // 1. CADASTRAR (POST) - Requisito do PDF
    @PostMapping
    public Tarefa criar(@RequestBody Tarefa tarefa) {
        return repository.save(tarefa); // Salva no banco e devolve a tarefa criada
    }

    // 2. CONSULTAR TODAS (GET) - Requisito do PDF
    @GetMapping
    public List<Tarefa> listarTodas() {
        return repository.findAll(); // SELECT * FROM tarefa
    }

    // 3. CONSULTAR POR ID (GET /{id}) - Requisito do PDF
    @GetMapping("/{id}")
    public Tarefa buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarefa não encontrada")); // Tenta achar, se não achar lança erro 404
    }

    // 4. ATUALIZAR (PUT /{id}) - Requisito do PDF
    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        tarefaAtualizada.setId(id); // Garante que estamos atualizando o ID certo
        return repository.save(tarefaAtualizada); // O .save() também serve para atualizar se o ID já existir!
    }

    // 5. REMOVER (DELETE /{id}) - Requisito do PDF
    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        repository.deleteById(id);
    }
}