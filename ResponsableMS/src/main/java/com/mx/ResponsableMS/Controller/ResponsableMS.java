package com.mx.ResponsableMS.Controller;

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

import com.mx.ResponsableMS.Dominio.Responsable;
import com.mx.ResponsableMS.Service.IResponsableServImp;

@RestController
@RequestMapping(path="/responsable")
public class ResponsableMS {
	
	@Autowired
	private IResponsableServImp service;
	
	// http://localhost:8022/responsable/listar
	@GetMapping("listar")
	public ResponseEntity<?> listar(){
		List<Responsable> responsable = service.listar();
		return(responsable.isEmpty())? ResponseEntity.noContent().build() : ResponseEntity.ok(responsable);
	}
	
	// http://localhost:8022/responsable/guardar
	@PostMapping("guardar")
	public ResponseEntity<?> guardar(@RequestBody Responsable r){
		Responsable existe = service.validacion(r.getNombre(), r.getContacto());
		if(existe != null) {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}else {
			existe = service.guadar(r);
			return ResponseEntity.status(HttpStatus.CREATED).body(existe);
		}
	}
	
	// http://localhost:8022/responsable/editar
	@PutMapping("editar")
	public ResponseEntity<?> editar(@RequestBody Responsable r){
		Responsable actual = service.guadar(r);
		return ResponseEntity.ok(actual);
	}
	
	// http://localhost:8022/responsable/eliminar
	@DeleteMapping("eliminar")
	public ResponseEntity<?> eliminar(@RequestParam int idResponsable ){
		service.eliminar(idResponsable);
		return ResponseEntity.noContent().build();
	}
	
	//http://localhost:8022/responsable/buscar
	@PostMapping("buscar")
	public ResponseEntity<?> buscar(@RequestParam int idResponsable){
		Responsable encontrado  =service.buscar(idResponsable);
		return(encontrado != null)? ResponseEntity.ok(encontrado) : ResponseEntity.notFound().build();
	}
	
	//http://localhost:8022/responsable/veterinaria
	@GetMapping(value = "/veterinaria/{veterinariaId}")
	public ResponseEntity<?> porVeterinaria(@PathVariable int veterinariaId){
		List<Responsable> r = service.porVeterinaria(veterinariaId);
		return(r.isEmpty())? ResponseEntity.noContent().build() : ResponseEntity.ok(r);
	}
	
	//http://localhost:8022/responsable/mascota
	@GetMapping("mascota/{responsableId}")
	public ResponseEntity<?> mascota(@PathVariable int responsableId){
		List<Object> lista = service.responsableMascota(responsableId);
		return ResponseEntity.ok(lista);
	}
	
}
