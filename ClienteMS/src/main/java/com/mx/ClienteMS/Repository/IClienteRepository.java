package com.mx.ClienteMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ClienteMS.Dominio.Cliente;

public interface IClienteRepository extends JpaRepository<Cliente, Integer>{
	Cliente findByNombreIgnoringCaseContainingAndDireccionIgnoringCaseContaining(String nombre, String direccion);
 
	
	

}
