package com.mx.MascotaMS.Service;

import java.util.List;

import com.mx.MascotaMS.Dominio.Mascota;

public interface IMascotaService {

	Mascota guardar(Mascota m);
	
	List<Mascota> listar();
	
	Mascota buscar(int idMascota);
	
	void eliminar(int idMascota);
}
