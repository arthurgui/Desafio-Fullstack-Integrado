import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Beneficio, BeneficioCreateRequest, TransferRequest } from './beneficio-api';

@Injectable({ providedIn: 'root' })
export class BeneficioService {
  private readonly baseUrl = '/api/v1/beneficios';

  constructor(private readonly http: HttpClient) {}

  list(): Observable<Beneficio[]> {
    return this.http.get<Beneficio[]>(this.baseUrl);
  }

  get(id: number): Observable<Beneficio> {
    return this.http.get<Beneficio>(`${this.baseUrl}/${id}`);
  }

  create(payload: BeneficioCreateRequest): Observable<Beneficio> {
    return this.http.post<Beneficio>(this.baseUrl, payload);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }

  transfer(payload: TransferRequest): Observable<void> {
    return this.http.post<void>(`${this.baseUrl}/transfer`, payload);
  }
}
