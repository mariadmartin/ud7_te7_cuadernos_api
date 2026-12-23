package eus.birt.dam.ad07.te7.api;

import jakarta.validation.constraints.*;

//DTO de ENTRADA: lo que envía el cliente (sin id)
public record CuadernoRequest(@NotBlank @Size(max = 100) String titulo, @NotBlank @Size(max = 60) String materia) {

}
