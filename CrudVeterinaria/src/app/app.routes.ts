import { Component } from '@angular/core';
import { Routes } from '@angular/router';
import { ListarCliente } from './Componentes/cliente/listar-cliente/listar-cliente';
import { GuardarCliente } from './Componentes/cliente/guardar-cliente/guardar-cliente';
import { EditarCliente } from './Componentes/cliente/editar-cliente/editar-cliente';
import { ListarVeterinaria } from './Componentes/veterinaria/listar-veterinaria/listar-veterinaria';
import { GuardarVeterinaria } from './Componentes/veterinaria/guardar-veterinaria/guardar-veterinaria';
import { EditarVeterinaria } from './Componentes/veterinaria/editar-veterinaria/editar-veterinaria';
import { ListarResponsable } from './Componentes/responsable/listar-responsable/listar-responsable';
import { GuardarResponsable } from './Componentes/responsable/guardar-responsable/guardar-responsable';
import { EditarResponsable } from './Componentes/responsable/editar-responsable/editar-responsable';
import { ListarMascota } from './Componentes/mascota/listar-mascota/listar-mascota';
import { GuardarMascota } from './Componentes/mascota/guardar-mascota/guardar-mascota';
import { EditarMascota } from './Componentes/mascota/editar-mascota/editar-mascota';
import { Login } from './Componentes/login/login';

export const routes: Routes = [

    {path:'', component:Login},
    {path:'listarCliente', component:ListarCliente},
    {path:'guadarCliente', component:GuardarCliente},
    {path:'editarCliente', component:EditarCliente},

    {path:'listarVeterinaria', component:ListarVeterinaria},
    {path:'guardarVeterinaria', component:GuardarVeterinaria},
    {path:'editarVeterinaria', component:EditarVeterinaria},

    {path:'listarResponsable', component:ListarResponsable},
    {path:'guardarResponsable', component:GuardarResponsable},
    {path:'editarResponsable', component:EditarResponsable},

    {path:'listarMascota', component:ListarMascota},
    {path:'guardarMascota', component:GuardarMascota},
    {path:'editarMascota', component:EditarMascota},


];
