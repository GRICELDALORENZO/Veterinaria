package com.mx.ApiGatewayVeterinaria.Config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfigVet {
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
		.cors(Customizer.withDefaults())
		.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(
				authorize -> authorize
				//.anyRequest().permitAll()
				.requestMatchers("/cliente/listar", "/cliente/buscar", "/v/listar","/v/buscar", "/responsable/listar","/responsable/buscar", "/mascota/listar","/mascota/buscar").permitAll() 
	            
				.requestMatchers("/guardar", "/editar", "/eliminar").hasAnyRole("USER", "ADMIN") 
				
	        	.anyRequest().authenticated())
		.formLogin(Customizer.withDefaults())
		.httpBasic(Customizer.withDefaults());
		return http.build();
				
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return NoOpPasswordEncoder.getInstance();
	}
	
	@Autowired
	DataSource dataSource;
	
	@Bean UserDetailsManager userDetailsManager() {
		JdbcUserDetailsManager manager = new JdbcUserDetailsManager(dataSource);
		manager.setUsersByUsernameQuery("SELECT NOMBRE, PASSWORD, 1 AS ENABLED FROM USUARIOS WHERE NOMBRE = ?");
		manager.setAuthoritiesByUsernameQuery("SELECT NOMBRE, ROL AS AUTHORITY FROM USUARIOS WHERE NOMBRE = ?");
		System.out.println(manager);
		return manager;
	}
}
