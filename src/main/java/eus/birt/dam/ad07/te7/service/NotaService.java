package eus.birt.dam.ad07.te7.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import eus.birt.dam.ad07.te7.api.NotaRequest;
import eus.birt.dam.ad07.te7.domain.Cuaderno;
import eus.birt.dam.ad07.te7.domain.Nota;
import eus.birt.dam.ad07.te7.repository.CuadernoRepository;
import eus.birt.dam.ad07.te7.repository.NotaRepository;

@Service
@Transactional(readOnly = true)
public class NotaService {

	private final NotaRepository notaRepository;
	private final CuadernoRepository cuadernoRepository;

	public NotaService(NotaRepository notaRepository, CuadernoRepository cuadernoRepository) {
		this.notaRepository = notaRepository;
		this.cuadernoRepository = cuadernoRepository;
	}

	// Busca el cuaderno de la peticion; si no existe -> 400 (dato invalido del cliente)
	private Cuaderno buscarCuaderno(Long cuadernoId) {
		return cuadernoRepository.findById(cuadernoId).orElseThrow(() -> new InvalidCuadernoException(cuadernoId));
	}

	// GET - Listar
	// Errores: ninguno (si no hay notas devuelve lista vacia, 200)
	public List<Nota> listar() {
		return notaRepository.findAll();
	}

	// GET BY ID
	// Errores: NotFoundException -> 404 Not Found (no existe la nota)
	public Nota obtener(Long id) {
		return notaRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("No existe la nota con el id: " + id));
	}

	// POST - Crear
	// Errores: InvalidCuadernoException -> 400 (el cuadernoId no existe);
	// body invalido (@Valid en el controlador) -> 400 Bad Request
	@Transactional
	public Nota crear(NotaRequest data) {
		Cuaderno cuaderno = buscarCuaderno(data.cuadernoId());
		return notaRepository.save(new Nota(data.titulo(), data.contenido(), data.fecha(), cuaderno));
	}

	// PUT - Actualizar (dirty checking: no hace falta save)
	// Errores: NotFoundException -> 404 (no existe la nota);
	// InvalidCuadernoException -> 400 (el cuadernoId no existe);
	// body invalido (@Valid en el controlador) -> 400 Bad Request
	@Transactional
	public Nota actualizar(Long id, NotaRequest data) {
		Nota nota = obtener(id);
		Cuaderno cuaderno = buscarCuaderno(data.cuadernoId());
		nota.actualizar(data.titulo(), data.contenido(), data.fecha(), cuaderno);
		return nota;
	}

	// DELETE - Borrar
	// Errores: NotFoundException -> 404 (no existe la nota). Si existe -> 204
	@Transactional
	public void eliminar(Long id) {
		notaRepository.delete(obtener(id));
	}

}
