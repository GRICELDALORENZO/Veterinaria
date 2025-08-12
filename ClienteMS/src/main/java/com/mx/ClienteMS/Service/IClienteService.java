package com.mx.ClienteMS.Service;

import java.util.List;

import com.mx.ClienteMS.Dominio.Cliente;

public interface IClienteService {
	
	Cliente guardar(Cliente c);
	
	List<Cliente> listar();
	
	Cliente buscar(int idCliente);
	
	void eliminar(int idCliente);

}
