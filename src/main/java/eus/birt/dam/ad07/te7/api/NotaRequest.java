package eus.birt.dam.ad07.te7.api;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

//DTO de ENTRADA: lo que envía el cliente (sin id)
public record NotaRequest(@NotBlank @Size(max = 100) String titulo, @NotBlank @Size(max = 2000) String contenido,
		@NotNull LocalDate fecha, @NotNull @Positive Long cuadernoId) {

}
