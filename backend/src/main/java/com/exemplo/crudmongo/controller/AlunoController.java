package com.exemplo.crudmongo.controller;

import com.exemplo.crudmongo.Model.Aluno;
import com.exemplo.crudmongo.service.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/alunos")
public class AlunoController {

    @Autowired
    private PessoaService service;

    @GetMapping("/media-enade")
    public ResponseEntity<Double> getMediaEnadeAtivos() {
        Double media = service.calcularMediaEnadeAtivos();
        return ResponseEntity.ok(media != null ? media : 0.0);
    }

    @GetMapping("/media-maior-enade")
    public ResponseEntity<List<Aluno>> getAlunosAcimaDaMedia() {
        Double media = service.calcularMediaEnadeAtivos();
        if (media == null) return ResponseEntity.ok(List.of());
        return ResponseEntity.ok(service.findAlunosAtivosAcimaMediaEnade(media));
    }
}