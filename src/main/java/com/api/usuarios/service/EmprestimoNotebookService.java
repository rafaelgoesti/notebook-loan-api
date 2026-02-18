package com.api.usuarios.service;
import com.api.usuarios.entity.EmprestimoNotebook;
import com.api.usuarios.entity.Funcionario;
import com.api.usuarios.entity.Notebook;
import com.api.usuarios.repository.EmprestimoNotebookRepository;
import com.api.usuarios.repository.NotebookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;

@Service
public class EmprestimoNotebookService {

    private final EmprestimoNotebookRepository emprestimoNotebookRepository;
    private final NotebookRepository notebookRepository;

    public EmprestimoNotebookService(EmprestimoNotebookRepository emprestimoNotebookRepository,
                                     NotebookRepository notebookRepository) {
        this.emprestimoNotebookRepository = emprestimoNotebookRepository;
        this.notebookRepository = notebookRepository;
    }

    public EmprestimoNotebook emprestimoNotebook(Funcionario funcionario, Notebook notebook) {
        LocalDate hoje = LocalDate.now();
        LocalDate devolucao = hoje.plusDays(7);

        if(funcionario.isPossuiNotebook()) { // retorna positivo
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Funcionario já possui notebook");
        }

        if (!notebook.isDisponivel()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Notebook não disponivel");
        }

        // marca o notebook como indisponível
        //notebook.setDisponivel(false);
        notebookRepository.save(notebook);

        // cria e salva o empréstimo
        EmprestimoNotebook emprestimoNotebook = new EmprestimoNotebook(
                funcionario,
                notebook,
                hoje,
                devolucao
        );

        funcionario.setPossuiNotebook(true);

        return emprestimoNotebookRepository.save(emprestimoNotebook);
    }
}
