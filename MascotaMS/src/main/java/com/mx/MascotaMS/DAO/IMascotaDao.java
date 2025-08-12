package com.mx.MascotaMS.DAO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.MascotaMS.Dominio.Mascota;


public interface IMascotaDao extends JpaRepository<Mascota, Integer> {

	List<Mascota> findByClienteId(int clienteId);
	List<Mascota> findByResponsableId(int responsableId);
	List<Mascota> findByVeterinariaId(int veterinariaId);
}
