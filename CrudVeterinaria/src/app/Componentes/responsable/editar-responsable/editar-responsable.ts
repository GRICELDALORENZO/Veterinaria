import { Component } from '@angular/core';
import { PeticionesWS } from '../../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { Responsable } from '../../../Entidad/Responsable';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-editar-responsable',
  imports: [FormsModule],
  templateUrl: './editar-responsable.html',
  styleUrl: './editar-responsable.css'
})
export class EditarResponsable {
  constructor(private peticiones : PeticionesWS, private router : Router){}

  responsable  =new Responsable();

  ngOnInit():void{
    this.buscar();
  }

  buscar(){
    const idResponsable = Number(localStorage.getItem("idResponsable"));
    this.peticiones.buscarR(idResponsable).subscribe(data =>{
      console.log(JSON.stringify(data));
      this.responsable = data;
    })
  }

  editar(){
    console.log(this.responsable);
    this.peticiones.editarR(this.responsable).subscribe(data =>{
      Swal.fire({
        title:"EDITAR",
        text: JSON.stringify(data),
        icon:"success"
      });
      this.router.navigate(['listarResponsable'])
    })
  }
}
