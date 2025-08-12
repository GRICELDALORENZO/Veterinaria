package com.mx.VeterinariaWS.Entidad;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;


@Data
public class Responsable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)//AUTO GENERAR EL ID
	private int idResponsable;
	private String nombre;
	private String contacto;
	private int veterinariaId;

}
