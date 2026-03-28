export type Beneficio = {
  id: number;
  nome: string;
  descricao: string | null;
  valor: number;
  ativo: boolean;
  version: number | null;
};

export type BeneficioCreateRequest = {
  nome: string;
  descricao?: string | null;
  valor: number;
  ativo?: boolean;
};

export type TransferRequest = {
  fromId: number;
  toId: number;
  amount: number;
};
