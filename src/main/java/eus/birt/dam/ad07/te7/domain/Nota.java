package eus.birt.dam.ad07.te7.domain;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "nota")
public class Nota {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "titulo", length = 100, nullable = false)
	private String titulo;

	@Column(name = "contenido", length = 2000, nullable = false)
	private String contenido;

	@Column(name = "fecha", nullable = false)
	private LocalDate fecha;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "cuaderno_id", nullable = false)
	private Cuaderno cuaderno;

	// Constructores

	protected Nota() {
	}

	public Nota(String titulo, String contenido, LocalDate fecha, Cuaderno cuaderno) {
		actualizar(titulo, contenido, fecha, cuaderno);
	}

	public void actualizar(String titulo, String contenido, LocalDate fecha, Cuaderno cuaderno) {
		this.titulo = titulo;
		this.contenido = contenido;
		this.fecha = fecha;
		this.cuaderno = cuaderno;
	}

	public Long getId() {
		return id;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getContenido() {
		return contenido;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public Cuaderno getCuaderno() {
		return cuaderno;
	}

}
