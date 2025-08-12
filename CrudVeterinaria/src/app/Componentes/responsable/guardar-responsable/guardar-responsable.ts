import { Component } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { PeticionesWS } from '../../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { Responsable } from '../../../Entidad/Responsable';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-guardar-responsable',
  imports: [FormsModule, ReactiveFormsModule],
  templateUrl: './guardar-responsable.html',
  styleUrl: './guardar-responsable.css'
})
export class GuardarResponsable {
  constructor(private peticiones:PeticionesWS, private router :Router){}
   responsable = new Responsable();

   guardar(){
    this.peticiones.guardarR(this.responsable).subscribe(data =>{
      console.log(JSON.stringify(data));
      Swal.fire({
              title: "GUARDAR",
            text:JSON.stringify(data),
            icon: "success",
            draggable: true
            });
            this.router.navigate(['listarResponsable']);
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
