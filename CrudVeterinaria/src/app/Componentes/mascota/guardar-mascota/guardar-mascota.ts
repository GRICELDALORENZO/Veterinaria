import { Component } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { PeticionesWS } from '../../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { Mascota } from '../../../Entidad/Mascota';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-guardar-mascota',
  imports: [FormsModule, ReactiveFormsModule],
  templateUrl: './guardar-mascota.html',
  styleUrl: './guardar-mascota.css'
})
export class GuardarMascota {
  constructor(private peticiones:PeticionesWS, private router:Router){}
  mascota = new Mascota();

  guardar(){
    this.peticiones.guardarM(this.mascota).subscribe( data =>{
      console.log(JSON.stringify(data)),
      Swal.fire({
            title: "GUARDAR",
            text:JSON.stringify(data),
            icon: "success",
            draggable: true
            });
            this.router.navigate(['listarMascota']);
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
