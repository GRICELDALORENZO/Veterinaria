package com.mx.VeterinariaWS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.VeterinariaWS.Dominio.Veterinaria;

public interface IVeterinariaRepository extends JpaRepository<Veterinaria, Integer> {
	Veterinaria findByNombreIgnoringCaseContainingAndDireccionIgnoringCaseContaining(String nombre, String direccion);

}
