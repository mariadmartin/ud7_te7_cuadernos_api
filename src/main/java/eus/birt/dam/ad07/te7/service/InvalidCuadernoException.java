package eus.birt.dam.ad07.te7.service;

// Se lanza cuando el cuadernoId de una nota no existe -> 400 Bad Request
public class InvalidCuadernoException extends RuntimeException {

	public InvalidCuadernoException(Long cuadernoId) {
		super("El cuaderno " + cuadernoId + " no existe");
	}

}
