import { Component } from '@angular/core';
import { PessoasService } from '../pessoas.service'; // Importação corrigida

@Component({
  selector: 'app-pessoas', // Verificado no teu projeto original
  templateUrl: './pessoas.component.html'
})
export class PessoasComponent {
  alunos: any[] = [];
  mediaCalculada: number | null = null;

  constructor(private pessoasService: PessoasService) {}

  calcularMedia() {
    this.pessoasService.calcularMediaEnade().subscribe(media => {
      this.mediaCalculada = media;
      alert('A média ENADE dos alunos ativos é: ' + media);
    });
  }

  filtrarAcimaDaMedia() {
    this.pessoasService.buscarAlunosAcimaMediaEnade().subscribe(dados => {
      this.alunos = dados;
    });
  }
}