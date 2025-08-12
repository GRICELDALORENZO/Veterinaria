import { Component } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { PeticionesWS } from '../../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { Cliente } from '../../../Entidad/Cliente';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-guardar-cliente',
  imports: [FormsModule, ReactiveFormsModule],
  templateUrl: './guardar-cliente.html',
  styleUrl: './guardar-cliente.css'
})
export class GuardarCliente {
  constructor(private peticiones:PeticionesWS, private router:Router){}

  cliente = new Cliente();

  guadar(){
     this.peticiones.guardarCliente(this.cliente).subscribe(data=>{
      console.log(JSON.stringify(data));
      Swal.fire({
      title: "GUARDAR",
      text:JSON.stringify(data),
      icon: "success",
      draggable: true
    });
    this.router.navigate(['listarCliente']);
  }, error =>{
  Swal.fire({
  icon: "error",
  title: "GUARDAR",
  text: JSON.stringify(error.error),
  footer: '<a href="#">Why do I have this issue?</a>'
});
  })
  }
}
