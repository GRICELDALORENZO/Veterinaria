import { Component } from '@angular/core';
import { PeticionesWS } from '../../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { Mascota } from '../../../Entidad/Mascota';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-listar-mascota',
  imports: [],
  templateUrl: './listar-mascota.html',
  styleUrl: './listar-mascota.css'
})
export class ListarMascota {
  constructor(private peticiones : PeticionesWS, private router : Router){}

  mascota !: Mascota[];
  mas  =new Mascota();

  ngOnInit():void{
    this.listar();
  }

  listar(){
    this.peticiones.listarM().subscribe(data =>{
      console.log(JSON.stringify(data));
      this.mascota=data;
    })
  }

  nuevaM(){
    this.router.navigate(['guardarMascota'])
  }

  editarM(idMascota : Number){
    localStorage.setItem('idMascota', idMascota.toString());
    this.router.navigate(['editarMascota'])
  }

  eliminarM(mascota : Mascota){
    Swal.fire({
      title:'¿Estas seguro?',
      text: `Eliminar la mascota "${mascota.nombre}"`,
      icon: `warning`,
      confirmButtonColor: "#3085d6",
        cancelButtonColor: "#d33",
        confirmButtonText: 'Sí, eliminar'
    }).then(data => {
            if (data.isConfirmed) {
              this.peticiones.eliminarM(mascota.idMascota).subscribe(() => {
                Swal.fire({
                  title: 'Eliminado!',
                  text: `La Mascota " ${mascota.nombre}" ha sido eliminada."`,
                  icon: 'success'
                });
                this.listar(); // Vuelve a cargar la lista
              });
            }
          });
  }
}
