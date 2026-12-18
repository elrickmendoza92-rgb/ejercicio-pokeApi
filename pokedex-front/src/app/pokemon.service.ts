
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PokemonService {
  private readonly baseUrl = 'http://localhost:8080/api/pokemon';

  constructor(private http: HttpClient) {}

  obtenerPorParam(param: string): Observable<any> {
    const limpio = param.trim().toLowerCase();
    return this.http.get(`${this.baseUrl}/${encodeURIComponent(limpio)}`);
  }

  obtenerAleatorio(): Observable<any> {
    return this.http.get(`${this.baseUrl}/random`);
  }
}