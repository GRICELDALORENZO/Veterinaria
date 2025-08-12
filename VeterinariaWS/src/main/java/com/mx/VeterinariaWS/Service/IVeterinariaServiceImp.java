package com.mx.VeterinariaWS.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mx.VeterinariaWS.ClientFeign.IResponsableClientFeign;
import com.mx.VeterinariaWS.ClientFeign.IResponsableClientFeign.IMascotaClientFeign;
import com.mx.VeterinariaWS.Dominio.Veterinaria;
import com.mx.VeterinariaWS.Entidad.Mascota;
import com.mx.VeterinariaWS.Entidad.Responsable;
import com.mx.VeterinariaWS.Repository.IVeterinariaRepository;

@Service
public class IVeterinariaServiceImp implements IVeterinariaSerive {

	@Autowired
	private IVeterinariaRepository repository;

	@Override
	public Veterinaria guardar(Veterinaria v) {
		// TODO Auto-generated method stub
		return repository.save(v);
	}

	@Override
	public List<Veterinaria> listar() {
		// TODO Auto-generated method stub
		return repository.findAll(Sort.by(Sort.Direction.ASC, "idVeterinaria"));
	}

	@Override
	public Veterinaria buscar(int idVeterinaria) {
		// TODO Auto-generated method stub
		return repository.findById(idVeterinaria).orElse(null);
	}

	@Override
	public void eliminar(int idVeterinaria) {
		// TODO Auto-generated method stub
		repository.deleteById(idVeterinaria);
		
	}
	public Veterinaria validacion(String nombre, String direccion) {
		return repository.findByNombreIgnoringCaseContainingAndDireccionIgnoringCaseContaining(nombre, direccion);
	}
	
	@Autowired
	private IResponsableClientFeign rClientFeign;
	
	public List<Responsable> traerResponsable(int idResponsable){
		return rClientFeign.porVeterinaria(idResponsable);
	}
	
	public List<Object> responsableVet(int idVeterinaria){
		List<Object> respuesta = new ArrayList<>();
		Veterinaria encontrado = repository.findById(idVeterinaria).orElse(null);
		if(encontrado == null) {
			respuesta.add("NO EXISTE LA VETERINARIA CON ID "+idVeterinaria);
		}else {
			respuesta.add(encontrado);
			List<Responsable> responsable = rClientFeign.porVeterinaria(idVeterinaria);
			if(responsable == null) {
				respuesta.add("NO HAY RESPONSABLES DE ESTA VETRINARIA ");
			}else {
				respuesta.add(responsable);
			}
		}
		return respuesta;
	}
	
	@Autowired
	private IMascotaClientFeign mClientFeign;
	
	public List<Mascota> traerMascota(int idMascota){
		return mClientFeign.porVeterinaria(idMascota);
	}
	
	public List<Object> MascotaVet(int idVeterinaria){
		List<Object> respuesta  = new ArrayList<>();
		Veterinaria encontrado = repository.findById(idVeterinaria).orElse(null);
		if(encontrado == null) {
			respuesta.add("NO EXISTE LA VETERINARIA CON ID "+idVeterinaria);
		}else {
			respuesta.add(encontrado);
			List<Mascota> mascota = mClientFeign.porVeterinaria(idVeterinaria);
			if(mascota == null) {
				respuesta.add("NO HAY DATOS DE MASCOTAS");
			}else {
				respuesta.add(mascota);
			}
		}
		return respuesta;
	}
}
