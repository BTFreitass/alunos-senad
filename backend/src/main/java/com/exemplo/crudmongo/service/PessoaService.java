import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AlunoService {
  private apiUrl = 'http://localhost:8080/api/alunos';

  constructor(private http: HttpClient) { }

  calcularMediaEnade(): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/media-enade`);
  }

  buscarAlunosAcimaMediaEnade(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/media-maior-enade`);
  }
}