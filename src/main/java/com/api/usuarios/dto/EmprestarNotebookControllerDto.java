package com.api.usuarios.dto;

import com.api.usuarios.entity.Funcionario;
import com.api.usuarios.entity.Notebook;

public record EmprestarNotebookControllerDto(
        Long funcionarioId,
        Long notebookId
) {}

