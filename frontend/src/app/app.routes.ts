import { Routes } from '@angular/router';
import { authGuard } from '@core';
import { AdminLayoutComponent } from '@theme/admin-layout/admin-layout.component';
import { AuthLayoutComponent } from '@theme/auth-layout/auth-layout.component';
import { DashboardComponent } from './routes/dashboard/dashboard.component';
import { Error403Component } from './routes/sessions/403.component';
import { Error404Component } from './routes/sessions/404.component';
import { Error500Component } from './routes/sessions/500.component';
import { LoginComponent } from './routes/sessions/login/login.component';
import { RegisterComponent } from './routes/sessions/register/register.component';
import { ContasListarComponent } from './routes/admin/contas/contas-listar/contas-listar.component';
import { ContasCriarComponent } from './routes/admin/contas/contas-criar/contas-criar.component';
import { ContasVerComponent } from './routes/admin/contas/contas-ver/contas-ver.component';
import { ContasAtualizarComponent } from './routes/admin/contas/contas-atualizar/contas-atualizar.component';
import { UsuariosAdminListarComponent } from './routes/admin/usuario/usuarios-admin-listar/usuarios-admin-listar.component';
import { UsuariosAdminCriarComponent } from './routes/admin/usuario/usuarios-admin-criar/usuarios-admin-criar.component';
import { UsuariosAdminVerComponent } from './routes/admin/usuario/usuarios-admin-ver/usuarios-admin-ver.component';
import { UsuariosAdminAtualizarComponent } from './routes/admin/usuario/usuarios-admin-atualizar/usuarios-admin-atualizar.component';
import { UsuariosListarComponent } from './routes/conta/usuario/usuarios-listar/usuarios-listar.component';
import { UsuariosVerComponent } from './routes/conta/usuario/usuarios-ver/usuarios-ver.component';
import { UsuariosCriarComponent } from './routes/conta/usuario/usuarios-criar/usuarios-criar.component';
import { UsuariosAtualizarComponent } from './routes/conta/usuario/usuarios-atualizar/usuarios-atualizar.component';


export const routes: Routes = [
  {
    path: '',
    component: AdminLayoutComponent,
    canActivate: [authGuard],
    canActivateChild: [authGuard],
    children: [
      { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
      { path: 'dashboard', component: DashboardComponent },
      { path: '403', component: Error403Component },
      { path: '404', component: Error404Component },
      { path: '500', component: Error500Component },
      { path: 'contas', component: ContasListarComponent },
      { path: 'contas/criar', component: ContasCriarComponent },
      { path: 'contas/ver/:id', component: ContasVerComponent },
      { path: 'contas/atualizar/:id', component: ContasAtualizarComponent },

      { path: 'usuariosAdmin', component: UsuariosAdminListarComponent },
      { path: 'usuariosAdmin/criar', component: UsuariosAdminCriarComponent },
      { path: 'usuariosAdmin/ver/:id', component: UsuariosAdminVerComponent },
      { path: 'usuariosAdmin/atualizar/:id', component: UsuariosAdminAtualizarComponent },


      { path: 'conta/usuarios', component: UsuariosListarComponent },
      { path: 'conta/usuarios/criar', component: UsuariosCriarComponent },
      { path: 'conta/usuarios/ver/:id', component: UsuariosVerComponent },
      { path: 'conta/usuarios/atualizar/:id', component: UsuariosAtualizarComponent },


      {
        path: 'design',
        loadChildren: () => import('./routes/design/design.routes').then(m => m.routes),
      },
      {
        path: 'material',
        loadChildren: () => import('./routes/material/material.routes').then(m => m.routes),
      },
      {
        path: 'media',
        loadChildren: () => import('./routes/media/media.routes').then(m => m.routes),
      },
      {
        path: 'forms',
        loadChildren: () => import('./routes/forms/forms.routes').then(m => m.routes),
      },
      {
        path: 'tables',
        loadChildren: () => import('./routes/tables/tables.routes').then(m => m.routes),
      },
      {
        path: 'profile',
        loadChildren: () => import('./routes/profile/profile.routes').then(m => m.routes),
      },
      {
        path: 'permissions',
        loadChildren: () => import('./routes/permissions/permissions.routes').then(m => m.routes),
      },
      {
        path: 'utilities',
        loadChildren: () => import('./routes/utilities/utilities.routes').then(m => m.routes),
      },
    ],
  },
  {
    path: 'auth',
    component: AuthLayoutComponent,
    children: [
      { path: 'login', component: LoginComponent },
      { path: 'register', component: RegisterComponent },
    ],
  },
  { path: '**', redirectTo: 'dashboard' },
];
