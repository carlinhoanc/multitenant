import { base64, capitalize, currentTimestamp, timeLeft } from './helpers';
import { Token , Tenant} from './interface';

export abstract class BaseToken {
  constructor(
    protected attributes: Token

  ) {}

  get acessToken() {
    return this.attributes.acessToken;
  }

  get schemas() {
    return this.attributes.schemas;
  }

  get usuarioToken() {
    return this.attributes.usuario;
  }

  get refreshToken() {
    return this.attributes.refreshToken;
  }

  get token_type() {
    return this.attributes.token_type ?? 'bearer';
  }

  get exp() {
    return this.attributes.exp;
  }

  valid() {
    return this.hasAccessToken() && !this.isExpired();
  }

  getBearerToken() {
    return this.acessToken
      ? [capitalize(this.token_type), this.acessToken].join(' ').trim()
      : '';
  }

  getToken() {
    return this.acessToken;
  }

  getschemas() {
    return this.schemas;
  }

  gerUsuarioToken() {
    return this.usuarioToken;
  }

  needRefresh() {
    return this.exp !== undefined && this.exp >= 0;
  }

  getRefreshTime() {
    return timeLeft((this.exp ?? 0) - 5);
  }

  private hasAccessToken() {
    return !!this.acessToken;
  }

  private isExpired() {
    return this.exp !== undefined && this.exp - currentTimestamp() <= 0;
  }
}

export class SimpleToken extends BaseToken {}

export class JwtToken extends SimpleToken {
  private _payload?: { exp?: number };

  static is(accessToken: string): boolean {
    try {
      const [_header] = accessToken.split('.');
      const header = JSON.parse(base64.decode(_header));

      return header.typ.toUpperCase().includes('JWT');
    } catch (e) {
      return false;
    }
  }

  get exp() {
    return this.payload?.exp;
  }

  private get payload(): { exp?: number } {
    if (!this.acessToken) {
      return {};
    }

    if (this._payload) {
      return this._payload;
    }

    const [, payload] = this.acessToken.split('.');
    const data = JSON.parse(base64.decode(payload));
    if (!data.exp) {
      data.exp = this.attributes.exp;
    }

    return (this._payload = data);
  }
}
