import { Component } from '@angular/core';
import { PeticionesWS } from '../../../Service/peticiones-ws';
import { Router } from '@angular/router';
import { Cliente } from '../../../Entidad/Cliente';
import { GuardarCliente } from '../guardar-cliente/guardar-cliente';
import Swal from 'sweetalert2';
import { Mascota } from '../../../Entidad/Mascota';


@Component({
  selector: 'app-listar-cliente',
  imports: [],
  templateUrl: './listar-cliente.html',
  styleUrl: './listar-cliente.css'
})
export class ListarCliente {
  constructor(private peticiones:PeticionesWS, private router:Router){}
  cliente !: Cliente[];
  clientes = new Cliente();

  ngOnInit():void{
    this.listarCliente();
  }

  listarCliente(){
    this.peticiones.listarCliente().subscribe(data =>{
      console.log(JSON.stringify(data));
      this.cliente=data;
    })
  }

  guardarCliente(){
    this.router.navigate(['guadarCliente']);
  }

  editarCliente(idCliente : Number){
    localStorage.setItem("idCliente", idCliente.toString());
    this.router.navigate(['editarCliente'])
  }

  eliminarCliente(clientes : Cliente){
    Swal.fire({
      title: '¿Estás seguro?',
      text: `Eliminar el Cliente "${clientes.idCliente}"`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: "#3085d6",
      cancelButtonColor: "#d33",
      confirmButtonText: 'Sí, eliminar'
    }).then(data => {
      if (data.isConfirmed) {
        this.peticiones.eliminarCliente(clientes.idCliente).subscribe(() => {
          Swal.fire({
            title: 'Eliminado!',
            text: `El Cliente " ${clientes.idCliente}" ha sido eliminado."`,
            icon: 'success'
          });
          this.listarCliente(); // Vuelve a cargar la lista
        });
      }
    });
  }

  verMascotas(idCliente : Number){
    this.peticiones.mascotaPorCliente(idCliente).subscribe({
      next:(data:any) => { // Se espera que el backend regrese un arreglo con dos elementos:
      // next: (data: { rol: Roles, usuarios: Usuario[] })
                                         // [0] = objeto Rol
                                         // [1] = arreglo de objetos Usuario

        const cliente = data[0];  // Se guarda el primer elemento como cliente
        const mascota = data[1];// Se guarda el elemento como mascota

        if(!Array.isArray(mascota) || mascota.length == 0){
          Swal.fire('Sin mascotas asiganados a este cliente');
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
              <th>Cliente ID</th>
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
          <td>${u.clienteId}</td>
        </tr>
      `).join('');// .join('') para unir el array en una cadena

      tablaMascotas += `</tbody></table>`;

      Swal.fire({
         title: `Mascotas del Cliente ${cliente.nombre} ID ${cliente.idCliente}`,
        html: tablaMascotas,
        width: '90%',
        confirmButtonText: 'OK'
      });

      }
    });
  }
}
