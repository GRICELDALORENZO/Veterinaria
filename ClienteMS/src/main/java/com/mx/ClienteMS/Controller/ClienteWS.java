package com.mx.ClienteMS.Controller;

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

import com.mx.ClienteMS.Dominio.Cliente;
import com.mx.ClienteMS.Service.IClienteServiceImp;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping(path="/cliente")
@Tag(name="Cliente", description = "Microservicio para la gestion de clietes de la veterinaria")
public class ClienteWS {
	
	@Autowired
	private IClienteServiceImp service;
	
	//url http://localhost:8020/cliente/listar
	@Operation(summary = "Mostrar Clientes", description = "Obetner todos los cliente ordenados por ID de la base de datos")
	@GetMapping("listar")
	public ResponseEntity<?> listar(){
		List<Cliente> cliente = service.listar();
		return(cliente.isEmpty())? ResponseEntity.noContent().build() : ResponseEntity.ok(cliente);
	}
	
	// http://localhost:8020/cliente/guardar
	@Operation(summary = "Guardar Clientes", description = "Se guarda un nuevo cliente en la base de datos que se recibe como parametro 201 si la peticion es exitosa")
	@PostMapping("/guardar")
	public ResponseEntity<?> guardar(@RequestBody Cliente c){
		Cliente nuevo = service.guardar(c);
		return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
	}
	
	// http://localhost:8020/cliente/editar
	@Operation(summary = "Actualizar cliente", description = "Se recibe como parametro un accesorio y si el ID eciste en la base de datos se sustituye por el anterior.")
	@PutMapping("editar")
	public ResponseEntity<?> editar(@RequestBody Cliente c){
		Cliente actual = service.guardar(c);
		return ResponseEntity.ok(actual);
	}
	
	// http://localhost:8020/cliente/eliminar
	@Operation(summary = "Elimnar CLiente", description = "Se elimina un cliente de la BD po medio de su ID, dando respuesta a un status NO_CONTENT.")
	@DeleteMapping("eliminar")
	public ResponseEntity<?> eliminar(@RequestParam int idCliente){
		service.eliminar(idCliente);
		return ResponseEntity.noContent().build();
	}
	
	// http://localhost:8020/cliente/buscar
	@Operation(summary = "Obtener cliente", description = "Se buscara un cliente a partir de su ID y se devuelve, si se encontro  con un status 200 y si no con un 404")
	@PostMapping("buscar")
	public ResponseEntity<?> buscar(@RequestParam int idCliente){
		Cliente encontro = service.buscar(idCliente);
		return(encontro != null)? ResponseEntity.ok(encontro) : ResponseEntity.notFound().build();
	}
	
	// http://localhost:8020/cliente/mascota
	@GetMapping("mascota/{clienteId}")
	public ResponseEntity<?> cliente(@PathVariable int clienteId){
		List<Object> lista = service.clienteMascota(clienteId);
		return ResponseEntity.ok(lista);
	}
	
	
}
