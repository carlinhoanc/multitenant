export interface Permissao {
   componente?: string,
   criar?:boolean,
   atualizar?:boolean,
   ver?:boolean,
   excluir?:boolean
}

export interface FiltroPermissao {
    componente?: string,
    tipo? : string
  }
