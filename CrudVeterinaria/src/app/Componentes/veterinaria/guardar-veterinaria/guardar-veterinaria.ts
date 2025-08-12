import { Component } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { PeticionesWS } from '../../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { Veterinaria } from '../../../Entidad/Veterinaria';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-guardar-veterinaria',
  imports: [FormsModule, ReactiveFormsModule],
  templateUrl: './guardar-veterinaria.html',
  styleUrl: './guardar-veterinaria.css'
})
export class GuardarVeterinaria {
  constructor(private peticiones:PeticionesWS, private router: Router){}

  veterinaria  =new Veterinaria();

  guardarV(){
    this.peticiones.guardarV(this.veterinaria).subscribe(data =>{
      console.log(JSON.stringify(data));
      Swal.fire({
        title: "GUARDAR",
      text:JSON.stringify(data),
      icon: "success",
      draggable: true
      });
      this.router.navigate(['listarVeterinaria']);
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
