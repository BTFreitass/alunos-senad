package com.exemplo.academyspring.controller;

import com.exemplo.academyspring.model.Aluno;
import com.exemplo.academyspring.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alunos")
public class AlunoController {

    @Autowired
    private AlunoRepository repository;

    @GetMapping("/media-enade")
    public ResponseEntity<Double> getMediaEnadeAtivos() {
        Double media = repository.calcularMediaEnadeAtivos();
        return ResponseEntity.ok(media != null ? media : 0.0);
    }

    @GetMapping("/media-maior-enade")
    public ResponseEntity<List<Aluno>> getAlunosAcimaDaMedia() {
        Double media = repository.calcularMediaEnadeAtivos();
        if (media == null) {
            return ResponseEntity.ok(List.of());
        }
        List<Aluno> alunos = repository.findAlunosAtivosAcimaMediaEnade(media);
        return ResponseEntity.ok(alunos);
    }
}