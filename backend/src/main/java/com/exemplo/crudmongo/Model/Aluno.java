package com.exemplo.academyspring.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Aluno")
public class Aluno {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String curso;
    private String matricula;
    private String nome;
    private String status;
    private String turno;
    private String email;
    private Double notaEnade;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Double getNotaEnade() { return notaEnade; }
    public void setNotaEnade(Double notaEnade) { this.notaEnade = notaEnade; }
}