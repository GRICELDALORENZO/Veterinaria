package com.mx.MascotaMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mx.MascotaMS.Dominio.Mascota;
import com.mx.MascotaMS.Service.IMascotaServiceImp;

@RestController
@RequestMapping(path="/mascota")
public class MascotaMS {

	@Autowired
	private IMascotaServiceImp service;
	
	//listar
	// http://localhost:8023/mascota/listar
	@GetMapping("listar")
	public ResponseEntity<?> listar(){
		List<Mascota> m = service.listar();
		return(m.isEmpty())? ResponseEntity.noContent().build() : ResponseEntity.ok(m);
	}
	
	//http://localhost:8023/mascota/guardar
	@PostMapping("guardar")
	public ResponseEntity<?> guardar(@RequestBody Mascota m){
		Mascota nuevo = service.guardar(m);
		return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
	}
	
	//http://localhost:8023/mascota/editar
	@PutMapping("editar")
	public ResponseEntity<?> editar(@RequestBody Mascota m){
		Mascota actual = service.guardar(m);
		return ResponseEntity.ok(actual);
	}
	
	//http://localhost:8023/mascota/eliminar
	@DeleteMapping("/eliminar/{idMascota}")
	public ResponseEntity<?> eliminar(@PathVariable int idMascota){
		service.eliminar(idMascota);
		return ResponseEntity.noContent().build();
	}
	
	//http://localhost:8023/mascota/buscar
	@PostMapping("buscar")
	public ResponseEntity<?> buscar(@RequestParam int idMascota){
		Mascota encontrado = service.buscar(idMascota);
		return(encontrado == null)? ResponseEntity.notFound().build() : ResponseEntity.ok(encontrado);
	}
	
	//http://localhost:8023/mascota/cliente
	@GetMapping("cliente/{clienteId}")
	public ResponseEntity<?> porCliente(@PathVariable int clienteId){
	List<Mascota> m = service.porCliente(clienteId);
	return(m.isEmpty())? ResponseEntity.noContent().build() : ResponseEntity.ok(m);
	}
	
		
	//http://localhost:8023/mascota/responsable
	@GetMapping("responsable/{responsableId}")
	public ResponseEntity<?> porResponsable(@PathVariable int responsableId){
		List<Mascota> m = service.porResponsable(responsableId);
		return(m.isEmpty())? ResponseEntity.noContent().build() : ResponseEntity.ok(m);
	}
	
	
	//http://localhost:8023/mascota/veterinaria
	@GetMapping("veterinaria/{veterinariaId}")
	public ResponseEntity<?> porVeterinaria(@PathVariable int veterinariaId){
		List<Mascota> m = service.porVeterinaria(veterinariaId);
		return(m.isEmpty())? ResponseEntity.noContent().build() : ResponseEntity.ok(m);
	}
 }
