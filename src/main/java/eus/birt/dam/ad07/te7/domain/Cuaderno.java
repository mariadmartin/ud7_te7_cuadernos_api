package eus.birt.dam.ad07.te7.domain;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "cuaderno")
public class Cuaderno {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "titulo", length = 100, nullable = false)
	private String titulo;

	@Column(name = "materia", length = 60, nullable = false)
	private String materia;

	@OneToMany(mappedBy = "cuaderno", cascade = CascadeType.REMOVE)
	private List<Nota> notas = new ArrayList<Nota>();

	// Constructores

	protected Cuaderno() {
	}

	public Cuaderno(String titulo, String materia) {
		actualizar(titulo, materia);
	}

	public void actualizar(String titulo, String materia) {
		this.titulo = titulo;
		this.materia = materia;
	}

	public Long getId() {
		return id;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getMateria() {
		return materia;
	}

}
