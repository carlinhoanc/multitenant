export interface Usuarios {
  id?: any;
  nome: string | undefined;
  senha?: string | undefined;
  sobrenome?: string;
  nomeSocial?: string;
  email: string | undefined;
  foto?: string;
  administrador?: boolean | any;
  status: boolean | any;
  grupoAcesso: any | undefined;
  dataAtivacao?: string;
  dataCancelamento?: string;
  ehAdministrador?: any;
  tipoAcessoId?: any;
}
