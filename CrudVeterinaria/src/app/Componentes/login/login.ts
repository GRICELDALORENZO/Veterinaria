import { Component } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { PeticionesWS } from '../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { ListarCliente } from '../cliente/listar-cliente/listar-cliente';

@Component({
  selector: 'app-login',
  imports: [FormsModule, ReactiveFormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class Login {
  nombre: string='';
  password: string='';

  constructor(private peticiones : PeticionesWS, private router :Router){}
  login(){
    this.peticiones.setAutorizacion(this.nombre, this.password);
      this.router.navigate(['listarCliente']);

  }

}
