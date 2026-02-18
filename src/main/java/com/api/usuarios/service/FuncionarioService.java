package com.api.usuarios.service;
import com.api.usuarios.entity.Funcionario;
import com.api.usuarios.repository.FuncionarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;

    public FuncionarioService(FuncionarioRepository funcionarioRepository){
        this.funcionarioRepository = funcionarioRepository;
    }

    public Funcionario criarFuncionario(String nome, String email){
        Funcionario funcionario = new Funcionario(nome, email);

        return funcionarioRepository.save(funcionario);
    }

    public List<Funcionario> listar(){
        return funcionarioRepository.findAll();
    }

    public Funcionario atualizarFuncionario(Long id, String nome, String email){
        Funcionario funcionario = funcionarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Funcionário não encontrado."));

        funcionario.setNome(nome);
        funcionario.setEmail(email);

        return funcionarioRepository.save(funcionario);
    }
}
