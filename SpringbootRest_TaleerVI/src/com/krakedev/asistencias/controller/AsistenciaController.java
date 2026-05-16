package com.krakedev.asistencias.controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.krakedev.asistencias.dto.Asistencia;
import com.krakedev.asistencias.dto.RegistroAsistencia;
import com.krakedev.asistencias.dto.ServicioAsistencia;

@RestController
@RequestMapping("/asistencias")
public class AsistenciaController {
	private final ServicioAsistencia servicioAsistencia;

	public AsistenciaController(ServicioAsistencia servicioAsistencia) {
		this.servicioAsistencia = servicioAsistencia;
	}
	
	@PostMapping("/{cedula}")
	public RegistroAsistencia registrarAsistencia(@PathVariable String cedula) {
		return servicioAsistencia.registrarAsistencia(cedula);
	}
	
	@GetMapping("/{cedula}")
	public ArrayList<Asistencia> consultarAsistencia(@PathVariable String cedula){
		return servicioAsistencia.consultarAsistencia(cedula);
	}
	
	
	
}