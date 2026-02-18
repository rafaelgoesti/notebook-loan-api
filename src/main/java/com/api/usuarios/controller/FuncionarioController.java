package com.api.usuarios.controller;
import com.api.usuarios.dto.CriarFuncionarioControllerDto;
import com.api.usuarios.dto.EmprestarNotebookControllerDto;
import com.api.usuarios.entity.EmprestimoNotebook;
import com.api.usuarios.entity.Funcionario;
import com.api.usuarios.entity.Notebook;
import com.api.usuarios.repository.FuncionarioRepository;
import com.api.usuarios.repository.NotebookRepository;
import com.api.usuarios.service.EmprestimoNotebookService;
import com.api.usuarios.service.FuncionarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionario")
public class FuncionarioController {

    private final FuncionarioService funcionarioService;
    private final FuncionarioRepository funcionarioRepository;
    private final NotebookRepository notebookRepository;
    private final EmprestimoNotebookService emprestimoNotebookService;

    public FuncionarioController(FuncionarioService funcionarioService, FuncionarioRepository funcionarioRepository, NotebookRepository notebookRepository, EmprestimoNotebookService emprestimoNotebookService) {
        this.funcionarioService = funcionarioService;
        this.funcionarioRepository = funcionarioRepository;
        this.notebookRepository = notebookRepository;
        this.emprestimoNotebookService = emprestimoNotebookService;
    }

    @PostMapping
    public ResponseEntity<?> criarFuncionario(@RequestBody CriarFuncionarioControllerDto dto) {
        Funcionario funcionario = funcionarioService.criarFuncionario(dto.nome(), dto.email());
        return ResponseEntity.status(HttpStatus.CREATED).body("Criado com successo!");
    }

    @PostMapping("/emprestimos")
    public EmprestimoNotebook criarEmprestimo(@RequestBody EmprestarNotebookControllerDto dto) {
        Funcionario funcionario = funcionarioRepository.findById(dto.funcionarioId())
                .orElseThrow(() -> new RuntimeException("Funcionario não encontrado"));
        Notebook notebook = notebookRepository.findById(dto.notebookId())
                .orElseThrow(() -> new RuntimeException("Notebook não encontrado"));

        return emprestimoNotebookService.emprestimoNotebook(funcionario, notebook);
    }

    @GetMapping
    public ResponseEntity<List<Funcionario>> listarFuncionarios(){
        List<Funcionario> funcionarios = funcionarioService.listar();
        return ResponseEntity.ok(funcionarios);
    }

    // Problema para resolver
    // Criar busca por Id
    // Criar o restante do CRUD do Notebook
    @PutMapping("/{id}")
    public Funcionario atualizar(@PathVariable Long id, String nome, String email) {
        return funcionarioService.atualizarFuncionario(id, nome, email);
    }
}