import { Component } from '@angular/core';
import { PeticionesWS } from '../../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { Mascota } from '../../../Entidad/Mascota';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-editar-mascota',
  imports: [FormsModule],
  templateUrl: './editar-mascota.html',
  styleUrl: './editar-mascota.css'
})
export class EditarMascota {
  constructor(private peticiones : PeticionesWS, private router : Router){}

  mascota = new Mascota();

  ngOnInit():void{
    this.buscar();

  }

  buscar(){
    const idMascota = Number(localStorage.getItem("idMascota"));
    this.peticiones.buscarM(idMascota).subscribe(data =>{
      this.mascota = data;
    })
  }

  editarM(){
    console.log(this.mascota);
    this.peticiones.editarM(this.mascota).subscribe(data =>{
      Swal.fire({
        title: "EDITAR",
        text: JSON.stringify(data),
        icon: "success"
      });
      this.router.navigate(['listarMascota']);
    })
  }
}
