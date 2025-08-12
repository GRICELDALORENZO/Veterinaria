package com.mx.ResponsableMS.Service;

import java.util.List;

import com.mx.ResponsableMS.Dominio.Responsable;

public interface IResponsableService {

	Responsable guadar(Responsable r);
	
	List<Responsable> listar();
	
	Responsable buscar(int idResponsable);
	
	void eliminar(int idResponsable);
}
