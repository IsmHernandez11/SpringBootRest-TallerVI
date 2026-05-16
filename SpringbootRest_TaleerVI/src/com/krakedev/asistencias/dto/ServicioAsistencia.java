package com.krakedev.asistencias.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

@Service
public class ServicioAsistencia {
	private ArrayList<RegistroAsistencia> registros = new ArrayList<>();
	private final ServicioEstudiantes servicioEstudiantes;

	public ServicioAsistencia(ServicioEstudiantes servicioEstudiantes) {
		this.servicioEstudiantes = servicioEstudiantes;
	}

	public RegistroAsistencia registrarAsistencia(String cedula) {
		// Buscar estudiante
		Estudiante estudiante = servicioEstudiantes.buscarPorCedula(cedula);

		// Si no existe
		if (estudiante == null) {
			return null;
		}

		// Crear asistencia
		Asistencia asistencia = new Asistencia(LocalDate.now(), LocalDateTime.now(), "P");

		// Crear registro
		RegistroAsistencia registro = new RegistroAsistencia(estudiante, asistencia);

		// Guardar en lista
		registros.add(registro);

		return registro;
	}

	public ArrayList<Asistencia> consultarAsistencia(String cedula) {
		ArrayList<Asistencia> asistencias = new ArrayList<>();

		for (RegistroAsistencia registro : registros) {
			if (registro.getEstudiante().getCedula().equals(cedula)) {
				asistencias.add(registro.getAsistencia());
			}
		}

		return asistencias;
	}
}
