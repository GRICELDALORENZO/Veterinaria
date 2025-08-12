package com.mx.MascotaMS.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mx.MascotaMS.DAO.IMascotaDao;
import com.mx.MascotaMS.Dominio.Mascota;

@Service
public class IMascotaServiceImp implements IMascotaService{

	@Autowired
	private IMascotaDao dao;

	@Override
	public Mascota guardar(Mascota m) {
		// TODO Auto-generated method stub
		return dao.save(m);
	}

	@Override
	public List<Mascota> listar() {
		// TODO Auto-generated method stub
		return dao.findAll(Sort.by(Sort.Direction.ASC, "idMascota"));
	}

	@Override
	public Mascota buscar(int idMascota) {
		// TODO Auto-generated method stub
		return dao.findById(idMascota).orElse(null);
	}

	@Override
	public void eliminar(int idMascota) {
		// TODO Auto-generated method stub
		dao.deleteById(idMascota);
	}
	
	public List<Mascota> porCliente(int clienteId){
		return dao.findByClienteId(clienteId);
	}
	
	public List<Mascota> porResponsable(int responsableId){
		return dao.findByResponsableId(responsableId);
	}
	
	public List<Mascota> porVeterinaria(int veterinariaId){
		return dao.findByVeterinariaId(veterinariaId);
	}
}
