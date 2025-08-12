import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { PeticionesWS } from '../../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { Veterinaria } from '../../../Entidad/Veterinaria';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-editar-veterinaria',
  imports: [FormsModule],
  templateUrl: './editar-veterinaria.html',
  styleUrl: './editar-veterinaria.css'
})
export class EditarVeterinaria {
  constructor(private peticones : PeticionesWS, private router:Router){}

  veterinaria = new Veterinaria();

  ngOnInit():void{
    this.buscar();
  }

  buscar(){
    const idVeterinaria = Number(localStorage.getItem("idVeterinaria"));
    this.peticones.buscarV(idVeterinaria).subscribe(data =>{
      console.log(JSON.stringify(data));
      this.veterinaria = data;
    })
  }

  editarv(){
    console.log(this.veterinaria);
    this.peticones.editarV(this.veterinaria).subscribe(data =>{
      Swal.fire({
              title: "EDITAR",
              text: JSON.stringify(data),
              icon: "success"
            });
            this.router.navigate(['listarVeterinaria']);
    })
  }

}
