package com.mx.MascotaMS.Dominio;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table
@Data
public class Mascota {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "vj_seq")
	@SequenceGenerator(name = "vj_seq", sequenceName = "S_ID_MTA", allocationSize = 1)
	private int idMascota;
	private String nombre;
	private String raza;
	private int edad;
	private String razonCita;
	private int clienteId;
	private int responsableId;
	private int veterinariaId;

}
