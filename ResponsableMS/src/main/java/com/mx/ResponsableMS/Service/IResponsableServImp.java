package com.mx.ResponsableMS.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mx.ResponsableMS.ClientFeign.IMascotaClienFeign;
import com.mx.ResponsableMS.Controller.ResponsableMS;
import com.mx.ResponsableMS.Dominio.Responsable;
import com.mx.ResponsableMS.Entidad.Mascota;
import com.mx.ResponsableMS.Repository.IResponsableRepository;

@Service
public class IResponsableServImp implements IResponsableService{

	@Autowired
	private IResponsableRepository repository;

    

	@Override
	public Responsable guadar(Responsable r) {
		// TODO Auto-generated method stub
		return repository.save(r);
	}

	@Override
	public List<Responsable> listar() {
		// TODO Auto-generated method stub
		return repository.findAll(Sort.by(Sort.Direction.ASC, "idResponsable"));
	}

	@Override
	public Responsable buscar(int idResponsable) {
		// TODO Auto-generated method stub
		return repository.findById(idResponsable).orElse(null);
	}

	@Override
	public void eliminar(int idResponsable) {
		// TODO Auto-generated method stub
		repository.deleteById(idResponsable);
	}
	
	public Responsable validacion(String nombre, String contacto) {
		return repository.findByNombreIgnoringCaseContainingAndContactoIgnoringCaseContaining(nombre, contacto);
	}
	
	public List<Responsable> porVeterinaria(int veterinariaId){
		return repository.findByVeterinariaId(veterinariaId);
	}
	
	@Autowired
	private IMascotaClienFeign mClienFeign;
	
	public List<Mascota> traerMascota(int idMascota){
		return mClienFeign.porResponsable(idMascota);
	}
	
	public List<Object> responsableMascota(int idResponsable){
		List<Object> respuesta = new ArrayList<>();
		Responsable encontrado = repository.findById(idResponsable).orElse(null);
		if(encontrado == null) {
			respuesta.add("NO HAY RESPONSABLE CON ID " +idResponsable);
		}else {
			respuesta.add(encontrado);
			List<Mascota> mascota = mClienFeign.porResponsable(idResponsable);
			if(mascota == null) {
				respuesta.add("NO HAY MASCOTAS");
			}else {
				respuesta.add(mascota);
			}
			
		}
		return respuesta;
	}
}

