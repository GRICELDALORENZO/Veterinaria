import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Cliente } from '../Entidad/Cliente';
import { Mascota } from '../Entidad/Mascota';
import { Veterinaria } from '../Entidad/Veterinaria';
import { Responsable } from '../Entidad/Responsable';

@Injectable({
  providedIn: 'root'
})
export class PeticionesWS {
   
  constructor(private http: HttpClient){}

  url = "http://localhost:9002/cliente"

  private nombre: string ='';
  private password: string = '';

  setAutorizacion(nombre:string, password:string){
    this.nombre = nombre;
    this.password = password;
  }

  private getHeaders(){
    return new HttpHeaders({
      'Authorization' : 'Basic '+btoa(`${this.nombre}:${this.password}`),
      'Content-Type': 'application/json'
    });
  }

  listarCliente(){
    return this.http.get<Cliente[]>(this.url+"/listar");
  }

  guardarCliente(cliente : Cliente){
    const headers = this.getHeaders();
    return this.http.post<String>(this.url+"/guardar", cliente, {headers});
  }  

  buscarCliente(idCliente : Number){
    const params = new HttpParams().set("idCliente", idCliente.toString());
    return this.http.post<Cliente>(this.url+"/buscar", null, {params});
  }

  editarCliente(cliente : Cliente){
    const headers = this.getHeaders();
    return this.http.put<String>(this.url+"/editar", cliente, {headers});
  }

  eliminarCliente(idCliente : Number){
    const headers = this.getHeaders();
    const params  = new HttpParams().set("idCliente", idCliente.toString());
    return this.http.delete<void>(this.url+"/eliminar", {params,headers});
  }

  mascotaPorCliente(idCliente : Number){
    const headers = this.getHeaders();
    return this.http.get<{cliente:Cliente, mascota : Mascota[]}>(`${this.url}/mascota/${idCliente}`, {headers});
  }

  url2="http://localhost:9002/v"
  listarV(){
    return this.http.get<Veterinaria[]>(this.url2+"/listar");
  }

  guardarV(veterinaria : Veterinaria){
    const headers = this.getHeaders();
    return this.http.post<String>(this.url2+"/guardar", veterinaria,{headers});
  }
  buscarV(idVeterinaria : Number){
    const params = new HttpParams().set("idVeterinaria", idVeterinaria.toString());
    return this.http.post<Veterinaria>(this.url2+"/buscar", null, {params});
  }

  editarV(veterinaria : Veterinaria){
    const headers = this.getHeaders();
    return this.http.put<String>(this.url2+"/editar", veterinaria, {headers});
  }

  eliminarV(idVeterinaria : Number){
    const headers = this.getHeaders();
    const params  = new HttpParams().set("idVeterinaria", idVeterinaria.toString());
    return this.http.delete<void>(this.url2+"/eliminar", {params, headers});
  }

  ResponsablePorVet(idVeterinaria : Number){
    const headers = this.getHeaders();
    return this.http.get<{veterinaria : Veterinaria, resposable : Responsable[]}>(`${this.url2}/responsable/${idVeterinaria}`, {headers});
  }

  mascotaPorVet(idVeterinaria : Number){
    const headers = this.getHeaders();
    return this.http.get<{veterinaria : Veterinaria, mascota : Mascota[]}>(`${this.url2}/mascota/${idVeterinaria}`,{headers});
  }

  url3="http://localhost:9002/responsable"
  listarR(){
    return this.http.get<Responsable[]>(this.url3+"/listar");
  }

  guardarR(responsable : Responsable){
    const headers = this.getHeaders();
    return this.http.post<String>(this.url3+"/guardar", responsable, {headers});
  }
  buscarR(idResponsable : Number){
    const params = new HttpParams().set("idResponsable", idResponsable.toString());
    return this.http.post<Responsable>(this.url3+"/buscar", null, {params});
  }

  editarR(responsable : Responsable){
    const headers = this.getHeaders();
    return this.http.put<String>(this.url3+"/editar", responsable, {headers});
  }

  eliminarR(idResponsable : Number){
    const headers = this.getHeaders();
    const params  = new HttpParams().set("idResponsable", idResponsable.toString());
    return this.http.delete<void>(this.url3+"/eliminar", {params, headers});
  }
  mascotaPorRespon(idResponsable : Number){
    const headers = this.getHeaders();
    return this.http.get<{responsable : Responsable, mascota : Mascota[]}>(`${this.url3}/mascota/${idResponsable}`, {headers});
  }

  url4="http://localhost:9002/mascota"
  listarM(){
    return this.http.get<Mascota[]>(this.url4+"/listar")
  }

  guardarM(mascota : Mascota){
    const headers = this.getHeaders();
    return this.http.post<String>(this.url4+"/guardar", mascota, {headers});
  }
  buscarM(idMascota : Number){
    const params = new HttpParams().set("idMascota", idMascota.toString());
    return this.http.post<Mascota>(this.url4+"/buscar", null, {params});
  }

  editarM(mascota : Mascota){
    const headers = this.getHeaders();
    return this.http.put<String>(this.url4+"/editar", mascota, {headers});
  }

  eliminarM(idMascota : Number){
    const headers = this.getHeaders();
    return this.http.delete<void>(`${this.url4}/eliminar/${idMascota}`, {headers});
  }
}
