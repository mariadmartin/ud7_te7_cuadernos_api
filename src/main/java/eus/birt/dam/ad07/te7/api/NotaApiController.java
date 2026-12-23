package eus.birt.dam.ad07.te7.api;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import eus.birt.dam.ad07.te7.domain.Nota;
import eus.birt.dam.ad07.te7.service.NotaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/notas")
public class NotaApiController {

	private NotaService service;

	public NotaApiController(NotaService service) {

		this.service = service;

	}

	// GET- Listar
	@GetMapping
	public List<NotaDto> all() {

		return service.listar().stream().map(NotaDto::from).toList();
	}

	// GET BY ID
	@GetMapping("/{id}")
	public NotaDto one(@PathVariable Long id) {

		Nota nota = service.obtener(id);

		return NotaDto.from(nota);

	}

	// POST - Crear
	@PostMapping
	public ResponseEntity<NotaDto> crear(@Valid @RequestBody NotaRequest data) {

		Nota nuevo = service.crear(data);

		URI location = URI.create("/api/notas/" + nuevo.getId());

		return ResponseEntity.created(location).body(NotaDto.from(nuevo));
	}

	// PUT -Actualizar
	@PutMapping("/{id}")
	public NotaDto actualizar(@PathVariable Long id, @Valid @RequestBody NotaRequest data) {

		Nota actualizado = service.actualizar(id, data);

		return NotaDto.from(actualizado);
	}

	// DELETE - Borrar
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {

		service.eliminar(id);
	}

}
