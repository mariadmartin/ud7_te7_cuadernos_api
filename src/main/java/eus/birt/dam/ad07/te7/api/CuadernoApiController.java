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

import eus.birt.dam.ad07.te7.domain.Cuaderno;
import eus.birt.dam.ad07.te7.service.CuadernoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/cuadernos")
public class CuadernoApiController {

	private final CuadernoService service;

	public CuadernoApiController(CuadernoService service) { // Inyeccion servicio

		this.service = service;
	}

	// GET- Listar
	@GetMapping
	public List<CuadernoDto> all() {

		return service.listar().stream().map(CuadernoDto::from).toList();
	}

	// GET BY ID
	@GetMapping("/{id}")
	public CuadernoDto one(@PathVariable Long id) {

		Cuaderno cuaderno = service.obtener(id);

		return CuadernoDto.from(cuaderno);
	}

	// POST - Crear
	@PostMapping
	public ResponseEntity<CuadernoDto> crear(@Valid @RequestBody CuadernoRequest data) {

		Cuaderno nuevo = service.crear(data);
		URI location = URI.create("/api/cuadernos/" + nuevo.getId());

		return ResponseEntity.created(location).body(CuadernoDto.from(nuevo));
	}

	// PUT -Actualizar
	@PutMapping("/{id}")
	public CuadernoDto update(@PathVariable Long id, @Valid @RequestBody CuadernoRequest data) {

		Cuaderno actualizado = service.actualizar(id, data);

		return CuadernoDto.from(actualizado);
	}

	// DELETE - Borrar
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		service.eliminar(id);
	}
}
