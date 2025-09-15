export interface UsuariosConta {
  status: boolean | any;
  nome: string | undefined;
  nomeSocial?: string;
  email: string | undefined;
  grupoAcesso: any | undefined;
  id?: any;
  sobrenome?: string;
  senha?: string | undefined;
  criadoEm?: string;
  dataCancelamento?: string;
  tipoAcessoId?: any;
}
