package eus.birt.dam.ad07.te7.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import eus.birt.dam.ad07.te7.api.CuadernoRequest;
import eus.birt.dam.ad07.te7.domain.Cuaderno;
import eus.birt.dam.ad07.te7.repository.CuadernoRepository;

@Service
@Transactional(readOnly = true)
public class CuadernoService {

	private final CuadernoRepository repository;

	public CuadernoService(CuadernoRepository cuadernoRepository) { // inyeccion por constructor

		this.repository = cuadernoRepository;
	}

	// GET - Listar
	// Errores: ninguno (si no hay cuadernos devuelve lista vacia, 200)
	public List<Cuaderno> listar() {

		return repository.findAll();
	}

	// GET BY ID
	// Errores: NotFoundException -> 404 Not Found (no existe el cuaderno)
	public Cuaderno obtener(Long id) {

		return repository.findById(id)
				.orElseThrow(() -> new NotFoundException("No existe el cuaderno con el id: " + id));

	}

	// POST - Crear
	// Errores: body invalido (@Valid en el controlador) -> 400 Bad Request;
	// este metodo no lanza excepciones propias
	@Transactional
	public Cuaderno crear(CuadernoRequest data) {

		return repository.save(new Cuaderno(data.titulo(), data.materia()));

	}

	// PUT - Actualizar
	// Errores: NotFoundException -> 404 (no existe el cuaderno);
	// body invalido (@Valid en el controlador) -> 400 Bad Request
	@Transactional
	public Cuaderno actualizar(Long id, CuadernoRequest data) {

		Cuaderno cuaderno = obtener(id);
		cuaderno.actualizar(data.titulo(), data.materia());

		return cuaderno;

	}

	// DELETE - Borrar
	// Errores: NotFoundException -> 404 (no existe el cuaderno).
	// Si existe: borra el cuaderno y sus notas (CascadeType.REMOVE) -> 204
	@Transactional
	public void eliminar(Long id) {

		Cuaderno cuaderno = obtener(id);
		repository.delete(cuaderno);

	}

}
