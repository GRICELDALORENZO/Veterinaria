import { Component } from '@angular/core';
import { PeticionesWS } from '../../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { Veterinaria } from '../../../Entidad/Veterinaria';
import Swal from 'sweetalert2';
import { Mascota } from '../../../Entidad/Mascota';
import { EditarVeterinaria } from '../editar-veterinaria/editar-veterinaria';
import { Responsable } from '../../../Entidad/Responsable';

@Component({
  selector: 'app-listar-veterinaria',
  imports: [],
  templateUrl: './listar-veterinaria.html',
  styleUrl: './listar-veterinaria.css'
})
export class ListarVeterinaria {

  constructor(private peticiones: PeticionesWS, private router: Router){}

  veterinaria !: Veterinaria[];
  vet = new Veterinaria();

  ngOnInit():void{
    this.listarV();
  }

  listarV(){
    this.peticiones.listarV().subscribe(data =>{
      console.log(JSON.stringify(data));
      this.veterinaria=data;
    })
  }

  nuevaV(){
    this.router.navigate(['guardarVeterinaria'])
  }

  editarV(idVeterinaria : Number){
    localStorage.setItem("idVeterinaria", idVeterinaria.toString());
    this.router.navigate(['editarVeterinaria'])
  }

  eliminarV(veterinaria : Veterinaria){
      Swal.fire({
        title: '¿Estás seguro?',
        text: `Eliminar la veterinaria "${veterinaria.nombre}"`,
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: "#3085d6",
        cancelButtonColor: "#d33",
        confirmButtonText: 'Sí, eliminar'
      }).then(data => {
        if (data.isConfirmed) {
          this.peticiones.eliminarV(veterinaria.idVeterinaria).subscribe(() => {
            Swal.fire({
              title: 'Eliminado!',
              text: `La veterinaria " ${veterinaria.idVeterinaria}" ha sido eliminado."`,
              icon: 'success'
            });
            this.listarV(); // Vuelve a cargar la lista
          });
        }
      });
    }

  verMascotas(idVeterinaria : Number){
      this.peticiones.mascotaPorVet(idVeterinaria).subscribe({
        next:(data:any) => { // Se espera que el backend regrese un arreglo con dos elementos:
        // next: (data: { rol: Roles, usuarios: Usuario[] })
                                           // [0] = objeto Rol
                                           // [1] = arreglo de objetos Usuario
  
          const veterinaria = data[0];  // Se guarda el primer elemento como cliente
          const mascota = data[1];// Se guarda el elemento como mascota
  
          if(!Array.isArray(mascota) || mascota.length == 0){
            Swal.fire('Sin mascotas asiganados a esta veterinaria');
            return;
          }
          let tablaMascotas =`
          <table class="table table-hover">
            <thead >
              <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Raza</th>
                <th>Edad</th>
                <th>Razon Cita</th>
                <th>Veterinaria ID</th>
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
            <td>${u.veterinariaId}</td>
          </tr>
        `).join('');// .join('') para unir el array en una cadena
  
        tablaMascotas += `</tbody></table>`;
  
        Swal.fire({
           title: `Mascotas d la veterinaria ${veterinaria.nombre} ID ${veterinaria.idVeterinaria}`,
          html: tablaMascotas,
          width: '90%',
          confirmButtonText: 'OK'
        });
  
        }
      });
    }

    verResponsale(idVeterinaria : Number){
      this.peticiones.ResponsablePorVet(idVeterinaria).subscribe({
        next:(data:any) => { // Se espera que el backend regrese un arreglo con dos elementos:
        // next: (data: { rol: Roles, usuarios: Usuario[] })
                                           // [0] = objeto Rol
                                           // [1] = arreglo de objetos Usuario
  
          const veterinaria = data[0];  // Se guarda el primer elemento como cliente
          const responsable = data[1];// Se guarda el elemento como mascota
  
          if(!Array.isArray(responsable) || responsable.length == 0){
            Swal.fire('Sin responsable asiganados a esta veterinaria');
            return;
          }
          let tablaRes =`
          <table class="table table-hover">
            <thead >
              <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>contacto</th>
                <th>veterinariaId</th>
              </tr>
            </thead>
            <tbody>
          `;
           // Recorremos cada usuario y creamos una fila de tabla para cada uno
        tablaRes += responsable.map((u: Responsable) => `
          <tr>
            <td>${u.idResponsable}</td>
            <td>${u.nombre}</td>
            <td>${u.contacto}</td>
            <td>${u.veterinariaId}</td>
          </tr>
        `).join('');// .join('') para unir el array en una cadena
  
        tablaRes += `</tbody></table>`;
  
        Swal.fire({
           title: `Responsable de la veterinaria ${veterinaria.nombre} ID ${veterinaria.idVeterinaria}`,
          html: tablaRes,
          width: '90%',
          confirmButtonText: 'OK'
        });
  
        }
      });
    }
  
}
