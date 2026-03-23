import { CommonModule } from '@angular/common';
import { Component, OnInit, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Beneficio, TransferenciaRequest } from '../../models/beneficio.model';
import { BeneficioService } from '../../services/beneficio.service';

@Component({
  selector: 'app-beneficios',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './beneficios.component.html',
  styleUrl: './beneficios.component.css'
})
export class BeneficiosComponent implements OnInit {
  private readonly service = inject(BeneficioService);
  private readonly fb = inject(FormBuilder);

  beneficios: Beneficio[] = [];
  mensagem = '';
  erro = '';
  editandoId: number | null = null;

  readonly beneficioForm = this.fb.nonNullable.group({
    nome: ['', [Validators.required]],
    descricao: [''],
    valor: [0, [Validators.required, Validators.min(0.01)]],
    ativo: [true, [Validators.required]]
  });

  readonly transferenciaForm = this.fb.nonNullable.group({
    fromId: [0, [Validators.required, Validators.min(1)]],
    toId: [0, [Validators.required, Validators.min(1)]],
    amount: [0, [Validators.required, Validators.min(0.01)]]
  });

  ngOnInit(): void {
    this.carregarBeneficios();
  }

  carregarBeneficios(): void {
    this.service.listar().subscribe({
      next: (data) => {
        this.beneficios = data;
      },
      error: (err) => {
        console.error('Erro ao carregar benefícios:', err);
        if (!this.mensagem) {
          this.erro = this.extrairMensagemErro(err);
        }
      }
    });
  }

  salvar(): void {
    this.limparMensagens();

    if (this.beneficioForm.invalid) {
      this.erro = 'Preencha os campos obrigatórios corretamente.';
      return;
    }

    const payload: Beneficio = {
      nome: this.beneficioForm.getRawValue().nome,
      descricao: this.beneficioForm.getRawValue().descricao,
      valor: Number(this.beneficioForm.getRawValue().valor),
      ativo: Boolean(this.beneficioForm.getRawValue().ativo)
    };

    const requisicao = this.editandoId !== null
      ? this.service.atualizar(this.editandoId, payload)
      : this.service.criar(payload);

    requisicao.subscribe({
      next: () => {
        this.mensagem = this.editandoId !== null
          ? 'Benefício atualizado com sucesso.'
          : 'Benefício criado com sucesso.';
        this.cancelarEdicao();
        this.carregarBeneficios();
      },
      error: (err) => {
        this.erro = this.extrairMensagemErro(err);
      }
    });
  }

  editar(beneficio: Beneficio): void {
    this.editandoId = beneficio.id ?? null;
    this.beneficioForm.setValue({
      nome: beneficio.nome,
      descricao: beneficio.descricao ?? '',
      valor: beneficio.valor,
      ativo: beneficio.ativo
    });
    this.limparMensagens();
  }

  excluir(id?: number): void {
    if (!id) {
      return;
    }

    const confirmou = window.confirm('Deseja realmente excluir este benefício?');
    if (!confirmou) {
      return;
    }

    this.limparMensagens();

    this.service.excluir(id).subscribe({
      next: () => {
        this.mensagem = 'Benefício excluído com sucesso.';
        this.carregarBeneficios();
      },
      error: (err) => {
        this.erro = this.extrairMensagemErro(err);
      }
    });
  }

  transferir(): void {
    this.limparMensagens();

    if (this.transferenciaForm.invalid) {
      this.erro = 'Preencha os dados da transferência corretamente.';
      return;
    }

    const raw = this.transferenciaForm.getRawValue();
    const payload: TransferenciaRequest = {
      fromId: Number(raw.fromId),
      toId: Number(raw.toId),
      amount: Number(raw.amount)
    };

    this.service.transferir(payload).subscribe({
      next: () => {
        this.mensagem = 'Transferência realizada com sucesso.';
        this.transferenciaForm.reset({
          fromId: 0,
          toId: 0,
          amount: 0
        });
        this.carregarBeneficios();
      },
      error: (err) => {
        this.erro = this.extrairMensagemErro(err);
      }
    });
  }

  cancelarEdicao(): void {
    this.editandoId = null;
    this.beneficioForm.reset({
      nome: '',
      descricao: '',
      valor: 0,
      ativo: true
    });
  }

  private limparMensagens(): void {
    this.mensagem = '';
    this.erro = '';
  }

  private extrairMensagemErro(err: unknown): string {
    const error = err as {
      error?: {
        mensagem?: string;
        message?: string;
      } | string;
      message?: string;
    };

    if (typeof error?.error === 'string') {
      return error.error;
    }

    return (
      error?.error?.mensagem ||
      error?.error?.message ||
      error?.message ||
      'Ocorreu um erro na operação.'
    );
  }
}
