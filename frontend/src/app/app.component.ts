import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Beneficio, BeneficioCreateRequest, TransferRequest } from './beneficio-api';
import { BeneficioService } from './beneficio.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  beneficios: Beneficio[] = [];
  loading = false;
  error: string | null = null;

  createModel: BeneficioCreateRequest = {
    nome: '',
    descricao: '',
    valor: 0,
    ativo: true
  };

  transferModel: TransferRequest = {
    fromId: 1,
    toId: 2,
    amount: 0
  };

  constructor(private readonly beneficioService: BeneficioService) {}

  ngOnInit(): void {
    this.refresh();
  }

  refresh(): void {
    this.loading = true;
    this.error = null;
    this.beneficioService.list().subscribe({
      next: (items) => {
        this.beneficios = items;
        this.loading = false;
      },
      error: (err) => {
        this.error = this.extractError(err);
        this.loading = false;
      }
    });
  }

  create(): void {
    this.loading = true;
    this.error = null;
    this.beneficioService.create(this.createModel).subscribe({
      next: () => {
        this.createModel = { nome: '', descricao: '', valor: 0, ativo: true };
        this.refresh();
      },
      error: (err) => {
        this.error = this.extractError(err);
        this.loading = false;
      }
    });
  }

  remove(id: number): void {
    this.loading = true;
    this.error = null;
    this.beneficioService.delete(id).subscribe({
      next: () => this.refresh(),
      error: (err) => {
        this.error = this.extractError(err);
        this.loading = false;
      }
    });
  }

  transfer(): void {
    this.loading = true;
    this.error = null;
    this.beneficioService.transfer(this.transferModel).subscribe({
      next: () => {
        this.transferModel = { ...this.transferModel, amount: 0 };
        this.refresh();
      },
      error: (err) => {
        this.error = this.extractError(err);
        this.loading = false;
      }
    });
  }

  private extractError(err: any): string {
    const apiDetail = err?.error?.detail;
    if (typeof apiDetail === 'string' && apiDetail.length > 0) {
      return apiDetail;
    }
    const apiTitle = err?.error?.title;
    if (typeof apiTitle === 'string' && apiTitle.length > 0) {
      return apiTitle;
    }
    return 'Falha ao comunicar com o backend';
  }
}
