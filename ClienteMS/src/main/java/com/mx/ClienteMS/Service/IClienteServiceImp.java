package com.mx.ClienteMS.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mx.ClienteMS.Clientfeign.IMascotaClientFeign;
import com.mx.ClienteMS.Dominio.Cliente;
import com.mx.ClienteMS.Entidad.Mascota;
import com.mx.ClienteMS.Repository.IClienteRepository;

@Service
public class IClienteServiceImp implements IClienteService{
	
	@Autowired 
	private IClienteRepository repository;

	@Override
	public Cliente guardar(Cliente c) {
		// TODO Auto-generated method stub
		return repository.save(c);
	}

	@Override
	public List<Cliente> listar() {
		// TODO Auto-generated method stub
		return repository.findAll(Sort.by(Sort.Direction.ASC, "idCliente"));
	}

	@Override
	public Cliente buscar(int idCliente) {
		// TODO Auto-generated method stub
		return repository.findById(idCliente).orElse(null);
	}

	@Override
	public void eliminar(int idCliente) {
		// TODO Auto-generated method stub
		repository.deleteById(idCliente);
	}
	
	public Cliente validacion(String nombre, String direccion) {
		return repository.findByNombreIgnoringCaseContainingAndDireccionIgnoringCaseContaining(nombre, direccion);
	}
	
	@Autowired
	private IMascotaClientFeign mClientFeign;
	
	public List<Mascota> traerMascotas(int idMascota){
		return mClientFeign.porCliente(idMascota);
	}
	 
	public List<Object> clienteMascota(int idCliente){
		List<Object> respuesta = new ArrayList<>();
		Cliente encontrado = repository.findById(idCliente).orElse(null);
		if(encontrado == null) {
			respuesta.add("NO HAY CLIENTE CON ID "+idCliente);
		}else {
			respuesta.add(encontrado);
			List<Mascota> mascota = mClientFeign.porCliente(idCliente);
			if(mascota == null) {
				respuesta.add("NO HAY MASCOTA");
			}else {
				respuesta.add(mascota);
			}
		}
		return respuesta;
	}
	
}
