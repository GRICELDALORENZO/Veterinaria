package com.mx.ResponsableMS.Dominio;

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
public class Responsable {
/* 
 * ID_RESPONSABLE NUMBER,
    NOMBRE         NVARCHAR2(50),
    CONTACTO       NVARCHAR2(50),
    VETERINARIA_ID NUMBER ,
 */
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "vj_seq")
	@SequenceGenerator(name = "vj_seq", sequenceName = "S_ID_VT", allocationSize = 1)
	private int idResponsable;
	private String nombre;
	private String contacto;
	private int veterinariaId;

}
