package com.mx.ResponsableMS.ClientFeign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mx.ResponsableMS.Entidad.Mascota;

@FeignClient(name="MascotaMS", url="http://localhost:8023", path="/mascota")
public interface IMascotaClienFeign {
	
	@GetMapping("responsable/{responsableId}")
	public List<Mascota> porResponsable(@PathVariable int responsableId);
	

}
