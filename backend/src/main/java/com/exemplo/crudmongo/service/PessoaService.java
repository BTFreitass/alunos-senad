package com.exemplo.crudmongo.service;

import com.exemplo.crudmongo.Model.Aluno;
import com.exemplo.crudmongo.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PessoaService {

    @Autowired
    private AlunoRepository repository;

    public Double calcularMediaEnadeAtivos() {
        return repository.calcularMediaEnadeAtivos();
    }

    public List<Aluno> findAlunosAtivosAcimaMediaEnade(Double media) {
        return repository.findAlunosAtivosAcimaMediaEnade(media);
    }
}