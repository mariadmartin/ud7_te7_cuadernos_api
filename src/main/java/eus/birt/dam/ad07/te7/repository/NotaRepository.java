package eus.birt.dam.ad07.te7.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

import eus.birt.dam.ad07.te7.domain.Nota;

public interface NotaRepository extends JpaRepository<Nota, Long> {

	// EntityGraph:trae el cuaderno en la misma consulta (JOIN), así no hay carga
	// perezosa fuera de la transacción
	@Override
	@EntityGraph(attributePaths = "cuaderno")
	List<Nota> findAll();

	@Override
	@EntityGraph(attributePaths = "cuaderno")
	Optional<Nota> findById(Long id);

}
