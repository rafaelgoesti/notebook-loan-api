package com.api.usuarios.entity;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "tb_emprestimo_notebook")
public class EmprestimoNotebook {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "funcionario_id")
    private Funcionario funcionario;

    @OneToOne
    @JoinColumn(name = "notebook_id")
    private Notebook notebook;

    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public EmprestimoNotebook(){

    }

    public EmprestimoNotebook(Funcionario funcionario, Notebook notebook,
                              LocalDate dataEmprestimo, LocalDate dataDevolucao){
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
        this.funcionario = funcionario;
        this.notebook = notebook;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public Notebook getNotebook() {
        return notebook;
    }

    public void setNotebook(Notebook notebook) {
        this.notebook = notebook;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }
}
