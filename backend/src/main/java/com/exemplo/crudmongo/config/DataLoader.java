package com.exemplo.crudmongo.config;

import com.exemplo.crudmongo.Model.Aluno;
import com.exemplo.crudmongo.repository.AlunoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final AlunoRepository repository;

    public DataLoader(AlunoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Se houver lógica de carga inicial aqui, certifique-se de usar Aluno.
        // Se estiver vazio ou der erro, pode apenas deixar o método vazio.
    }
}