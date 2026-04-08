package com.exemplo.academyspring.repository;

import com.exemplo.academyspring.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Integer> {
    
    @Query("SELECT AVG(a.notaEnade) FROM Aluno a WHERE a.status = 'ATIVO'")
    Double calcularMediaEnadeAtivos();

    @Query("SELECT a FROM Aluno a WHERE a.status = 'ATIVO' AND a.notaEnade >= :media")
    List<Aluno> findAlunosAtivosAcimaMediaEnade(@Param("media") Double media);
}