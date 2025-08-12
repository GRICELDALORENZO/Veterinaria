package com.mx.ResponsableMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ResponsableMS.Dominio.Responsable;

public interface IResponsableRepository extends JpaRepository<Responsable, Integer>{

	Responsable findByNombreIgnoringCaseContainingAndContactoIgnoringCaseContaining(String nombre, String contacto);
	
	List<Responsable> findByVeterinariaId(int veterinariaId);
}
