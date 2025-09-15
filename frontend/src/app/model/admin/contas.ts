export interface Contas {
  id?: any;
  status: boolean | any;
  lixeira?: boolean | any;
  nome: string | any;
  dataAtivacao?: string;
  dataCancelamento?: string;
  quantidadeUsuarios: any | undefined;
  email: string | any;
  criadoPor?: string | any;
  schemaName?: string | any;
}

export interface ContasUp {
  id?: any;
  status: boolean | any;
  lixeira?: boolean | any;
  nome: string | any;
  dataAtivacao?: string;
  dataCancelamento?: string;
  quantidadeUsuarios: any | undefined;
  email: string | any;
}

export interface ContaUsuarioLogin {
  schema: string;
  conta: string;
  selecionado?: boolean;
}
