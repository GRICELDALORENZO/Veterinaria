import { Component } from '@angular/core';
import { PeticionesWS } from '../../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { Responsable } from '../../../Entidad/Responsable';
import Swal from 'sweetalert2';
import { Mascota } from '../../../Entidad/Mascota';

@Component({
  selector: 'app-listar-responsable',
  imports: [],
  templateUrl: './listar-responsable.html',
  styleUrl: './listar-responsable.css'
})
export class ListarResponsable {
  constructor(private peticiones : PeticionesWS, private router:Router){}

  responsable !: Responsable[];
  res = new Responsable();

  ngOnInit():void{
    this.listar();
  }

  listar(){
    this.peticiones.listarR().subscribe(data =>{
      console.log(JSON.stringify(data));
      this.responsable=data;
    })
  }

  nuevoR(){
    this.router.navigate(['guardarResponsable'])
  }

  editarR(idResponsable : Number){
    localStorage.setItem("idResponsable", idResponsable.toString());
    this,this.router.navigate(['editarResponsable'])
  }

  eliminarV(responsable : Responsable){
        Swal.fire({
          title: '¿Estás seguro?',
          text: `Eliminar al responsable "${responsable.nombre}"`,
          icon: 'warning',
          showCancelButton: true,
          confirmButtonColor: "#3085d6",
          cancelButtonColor: "#d33",
          confirmButtonText: 'Sí, eliminar'
        }).then(data => {
          if (data.isConfirmed) {
            this.peticiones.eliminarR(responsable.idResponsable).subscribe(() => {
              Swal.fire({
                title: 'Eliminado!',
                text: `El responsable " ${responsable.nombre}" ha sido eliminado."`,
                icon: 'success'
              });
              this.listar(); // Vuelve a cargar la lista
            });
          }
        });
      }

  verMascotas(idResponsable: Number) {
    this.peticiones.mascotaPorRespon(idResponsable).subscribe({
      next: (data: any) => { // Se espera que el backend regrese un arreglo con dos elementos:
        // next: (data: { rol: Roles, usuarios: Usuario[] })
        // [0] = objeto Rol
        // [1] = arreglo de objetos Usuario

        const responsable = data[0];  // Se guarda el primer elemento como cliente
        const mascota = data[1];// Se guarda el elemento como mascota

        if (!Array.isArray(mascota) || mascota.length == 0) {
          Swal.fire('Sin mascotas asiganados a este responsable');
          return;
        }
        let tablaMascotas = `
                <table class="table table-hover">
                  <thead >
                    <tr>
                      <th>ID</th>
                      <th>Nombre</th>
                      <th>Raza</th>
                      <th>Edad</th>
                      <th>Razon Cita</th>
                      <th>Responsable ID</th>
                    </tr>
                  </thead>
                  <tbody>
                `;
        // Recorremos cada usuario y creamos una fila de tabla para cada uno
        tablaMascotas += mascota.map((u: Mascota) => `
                <tr>
                  <td>${u.idMascota}</td>
                  <td>${u.nombre}</td>
                  <td>${u.raza}</td>
                  <td>${u.edad}</td>
                  <td>${u.razonCita}</td>
                  <td>${u.responsableId}</td>
                </tr>
              `).join('');// .join('') para unir el array en una cadena

        tablaMascotas += `</tbody></table>`;

        Swal.fire({
          title: `Mascotas del Responsable ${responsable.nombre} ID ${responsable.idResponsable}`,
          html: tablaMascotas,
          width: '90%',
          confirmButtonText: 'OK'
        });

      }
    });
  }
}
