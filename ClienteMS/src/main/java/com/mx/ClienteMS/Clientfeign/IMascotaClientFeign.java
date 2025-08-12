package com.mx.ClienteMS.Clientfeign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mx.ClienteMS.Entidad.Mascota;

@FeignClient(name="MascotaMS", url="http://localhost:8023", path="/mascota")
public interface IMascotaClientFeign {
	
	@GetMapping("cliente/{clienteId}")
	public List<Mascota> porCliente(@PathVariable int clienteId);
	
}
