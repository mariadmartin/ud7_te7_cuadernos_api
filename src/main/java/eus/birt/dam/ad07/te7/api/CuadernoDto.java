package eus.birt.dam.ad07.te7.api;

import eus.birt.dam.ad07.te7.domain.Cuaderno;

//DTO de SALIDA: lo que devuelve la API
public record CuadernoDto(Long id, String titulo, String materia) {
	public static CuadernoDto from(Cuaderno cuaderno) {

		return new CuadernoDto(cuaderno.getId(), cuaderno.getTitulo(), cuaderno.getMateria());

	}
}
