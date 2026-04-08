import { Component } from '@angular/core';
import { AlunoService } from './aluno.service';

@Component({
  selector: 'app-alunos',
  templateUrl: './alunos.component.html'
})
export class AlunosComponent {
  alunos: any[] = [];
  mediaCalculada: number | null = null;

  constructor(private alunoService: AlunoService) {}

  calcularMedia() {
    this.alunoService.calcularMediaEnade().subscribe(media => {
      this.mediaCalculada = media;
      alert('A média ENADE dos alunos ativos é: ' + media);
    });
  }

  filtrarAcimaDaMedia() {
    this.alunoService.buscarAlunosAcimaMediaEnade().subscribe(dados => {
      this.alunos = dados;
    });
  }
