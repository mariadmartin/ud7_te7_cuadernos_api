package eus.birt.dam.ad07.te7.api;

import java.time.LocalDate;

import eus.birt.dam.ad07.te7.domain.Nota;

//DTO de SALIDA: lo que devuelve la API
public record NotaDto(Long id, String titulo, String contenido, LocalDate fecha, Long cuadernoId,
		String cuadernoTitulo) {

	public static NotaDto from(Nota nota) {

		return new NotaDto(nota.getId(), nota.getTitulo(), nota.getContenido(), nota.getFecha(),
				nota.getCuaderno().getId(), nota.getCuaderno().getTitulo());

	}
}
