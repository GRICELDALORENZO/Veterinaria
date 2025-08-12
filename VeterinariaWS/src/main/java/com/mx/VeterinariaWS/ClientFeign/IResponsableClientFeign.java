package com.mx.VeterinariaWS.ClientFeign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mx.VeterinariaWS.Entidad.Mascota;
import com.mx.VeterinariaWS.Entidad.Responsable;

@FeignClient(name = "ResponsableMS", url = "http://localhost:8022", path = "/responsable")
public interface IResponsableClientFeign {

	@GetMapping(value = "/veterinaria/{veterinariaId}")
	public List<Responsable> porVeterinaria(@PathVariable int veterinariaId);

	@FeignClient(name = "MascotaMS", url = "http://localhost:8023", path = "/mascota")
	public interface IMascotaClientFeign {

		@GetMapping("veterinaria/{veterinariaId}")
		public List<Mascota> porVeterinaria(@PathVariable int veterinariaId);
		
	}
}