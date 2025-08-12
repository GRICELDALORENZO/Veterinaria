package com.mx.VeterinariaWS.Service;

import java.util.List;

import com.mx.VeterinariaWS.Dominio.Veterinaria;

public interface IVeterinariaSerive {

	Veterinaria guardar(Veterinaria v);
	
	List<Veterinaria> listar();
	
	Veterinaria buscar(int idVeterinaria);
	
	void eliminar(int idVeterinaria);
}
