package com.api.usuarios.controller;
import com.api.usuarios.dto.CriarNotebookControllerDto;
import com.api.usuarios.entity.Notebook;
import com.api.usuarios.service.NotebookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("notebook")
public class NotebookController {

    private final NotebookService notebookService;

    public NotebookController(NotebookService notebookService) {
        this.notebookService = notebookService;
    }

    @PostMapping
    public ResponseEntity<?> criarNotebook(@RequestBody CriarNotebookControllerDto dto){
        Notebook notebook =  notebookService.create(
                dto.marca(),
                dto.modelo(),
                dto.disponivel()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body("Livro criado com sucesso!");
    }

    @GetMapping
    public ResponseEntity<List<Notebook>> listarNotebooks(){
        List<Notebook> notebooks = notebookService.listarNotebooks();
        return ResponseEntity.ok(notebooks);
    }
}
