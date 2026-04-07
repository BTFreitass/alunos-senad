import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class PessoasService {
  private apiAlunos = '/api/alunos'; // O Nginx redireciona /api para o backend

  constructor(private http: HttpClient) {}

  // Método para calcular a média ENADE dos alunos ativos
  calcularMediaEnade(): Observable<number> {
    return this.http.get<number>(`${this.apiAlunos}/media-enade`);
  }

  // Método para pesquisar alunos com nota igual ou superior à média
  buscarAlunosAcimaMediaEnade(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiAlunos}/media-maior-enade`);
  }
}