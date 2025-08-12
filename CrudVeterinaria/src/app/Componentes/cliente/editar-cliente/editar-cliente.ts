import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { PeticionesWS } from '../../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { Cliente } from '../../../Entidad/Cliente';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-editar-cliente',
  imports: [FormsModule],
  templateUrl: './editar-cliente.html',
  styleUrl: './editar-cliente.css'
})
export class EditarCliente implements OnInit {
  constructor(private peticiones : PeticionesWS, private router:Router){}

  cliente = new Cliente();

  ngOnInit():void{
    this.buscar();
  }
  buscar(){
    const idCliente = Number(localStorage.getItem("idCliente"));
    this.peticiones.buscarCliente(idCliente).subscribe(data =>{
      console.log(JSON.stringify(data));
      this.cliente = data;
    })

  }
  editar(){
    console.log(this.cliente);
    this.peticiones.editarCliente(this.cliente).subscribe(data =>{
       Swal.fire({
        title: "EDITAR",
        text: JSON.stringify(data),
        icon: "success"
      });
      this.router.navigate(['listarCliente']);
    })
  }
}
