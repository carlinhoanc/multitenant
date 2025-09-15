export interface User {
  [prop: string]: any;

  id?: number | string | null;
  name?: string;
  email?: string;
  avatar?: string;
  roles?: any[];
  permissions?: any[];
}

export interface Token {
  [prop: string]: any;

  acessToken: string;
  token_type?: string;
  expiresIn?: number;
  exp?: number;
  refreshToken?: string;
}

export interface Tenant {
  [prop: string]: any;
  tenant?: string;
}
