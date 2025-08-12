package com.mx.ClienteMS.Dominio;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table
@Data
public class Cliente {
	/*
	CREATE TABLE CLIENTES (
		    ID_CLIENTE     NUMBER PRIMARY KEY,
		    NOMBRE         NVARCHAR2(50),
		    DIRECCION      NVARCHAR2(100),
		    CONTACTO       NUMBER(10)
		);*/
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idCliente;
	private String nombre;
	private String direccion;
	private String contacto;
	
}
