package com.mx.VeterinariaWS.Controller;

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

import com.mx.VeterinariaWS.Dominio.Veterinaria;
import com.mx.VeterinariaWS.Service.IVeterinariaServiceImp;

import jakarta.ws.rs.Path;

@RestController
@RequestMapping(path="/v")
public class VeterinaWS {
	
	@Autowired
	private IVeterinariaServiceImp service;
	
	//http://localhost:8021/v/listar
	@GetMapping("listar")
	public ResponseEntity<?> listar(){
		List<Veterinaria> veterianaria = service.listar();
		return(veterianaria.isEmpty())? ResponseEntity.noContent().build() : ResponseEntity.ok(veterianaria);
	}
	
	//http://localhost:8021/v/guardar
	@PostMapping("guardar")
	public ResponseEntity<?> guardar(@RequestBody Veterinaria v){
		Veterinaria existe = service.validacion(v.getNombre(), v.getDireccion());
		if(existe != null) {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}else {
			existe =service.guardar(v);
			return ResponseEntity.status(HttpStatus.CREATED).body(existe);
		}
	}
	
	//http://localhost:8021/v/editar
	@PutMapping("editar")
	public ResponseEntity<?> editar(@RequestBody Veterinaria v){
		Veterinaria actual = service.guardar(v);
		return ResponseEntity.ok(actual);
	}
	
	//http://localhost:8021/v/eliminar
	@DeleteMapping("eliminar")
	public ResponseEntity<?> eliminar(@RequestParam int idVeterinaria){
		service.eliminar(idVeterinaria);
		return ResponseEntity.noContent().build();
	}
	
	//http://localhost:8021/v/buscar
	@PostMapping("buscar")
	public ResponseEntity<?> buscar(@RequestParam int idVeterinaria){
		Veterinaria encontrado = service.buscar(idVeterinaria);
		return(encontrado != null)? ResponseEntity.ok(encontrado) : ResponseEntity.notFound().build();
	}
	
	//http://localhost:8021/v/responsable
	@GetMapping("responsable/{veterinariaId}")
	public ResponseEntity<?> responsable(@PathVariable int veterinariaId){
		List<Object> lista = service.responsableVet(veterinariaId);
		return ResponseEntity.ok(lista);
	}
	
	//http://localhost:8021/v/mascota
	@GetMapping("mascota/{veterinariaId}")
	public ResponseEntity<?> mascota(@PathVariable int veterinariaId){
		List<Object> lista = service.MascotaVet(veterinariaId);
		return ResponseEntity.ok(lista);
	}
}
