package com.api.usuarios.service;
import com.api.usuarios.entity.Notebook;
import com.api.usuarios.repository.NotebookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotebookService {

    private final NotebookRepository notebookRepository;

    public NotebookService(NotebookRepository notebookRepository){
        this.notebookRepository = notebookRepository;
    }

    public Notebook create(String marca, String modelo, Boolean disponivel){
        Notebook notebook = new Notebook(
                marca,
                modelo,
                disponivel
        );
        return notebookRepository.save(notebook);
    }

    public List<Notebook> listarNotebooks(){
        return notebookRepository.findAll();
    }
}
