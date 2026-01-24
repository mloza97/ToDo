/**
 *
 */
package com.solutions.todo.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;

/**
 * Clase que define un objeto de base de datos
 */
@Entity
@Table(name = "Catalogos")
public class Catalogo implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_catalogo")
	private int idCatalogo;

	@NotNull(message = "no puede estar vacio.")
	@Column(name = "clave", unique = true, nullable = false)
	private String clave;

	@NotNull(message = "no puede estar vacio.")
	@Column(name = "nombre", nullable = false)
	private String nombre;

	@NotNull(message = "no puede estar vacio.")
	@Column(name = "descripcion", nullable = false)
	private String descripcion;
	
	@Column(name = "tipo")
	private String tipo;
	
	@NotNull(message = "no puede estar vacio.")
	@Column(name = "es_padre", nullable = false)
	private Boolean esPadre;

	// Relación recursiva: muchos hijos → un padre
	@JsonIgnoreProperties({"idCatalogo", "clave", "nombre", "tipo", "hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_padre")
    private Catalogo idPadre;

    // Relación recursiva: un padre → muchos hijos
	@JsonIgnore
    @OneToMany(mappedBy = "idPadre", cascade = CascadeType.ALL)
    private List<Catalogo> hijos = new ArrayList<>();
    
    @Column(name = "usuario_creacion")
	private String usuarioCreacion;

	@Column(name = "fecha_creacion")
	@Temporal(TemporalType.TIMESTAMP)
	private LocalDateTime fechaCreacion;

	@Column(name = "usuario_modificacion")
	private String usuarioModificacion;

	@Column(name = "fecha_modificacion")
	@Temporal(TemporalType.TIMESTAMP)
	private LocalDateTime fechaModificacion;

	/**
	 * CONSTRUCTOR VACIO
	 */
	public Catalogo() {
		// TODO Auto-generated constructor stub
	}

	public Catalogo(int idCatalogo, @NotNull(message = "no puede estar vacio.") String clave,
			@NotNull(message = "no puede estar vacio.") String nombre,
			@NotNull(message = "no puede estar vacio.") String descripcion) {
		super();
		this.idCatalogo = idCatalogo;
		this.clave = clave;
		this.nombre = nombre;
		this.descripcion = descripcion;
	}

	public int getIdCatalogo() {
		return idCatalogo;
	}

	public void setIdCatalogo(int idCatalogo) {
		this.idCatalogo = idCatalogo;
	}

	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	public Boolean getEsPadre() {
		return esPadre;
	}

	public void setEsPadre(Boolean esPadre) {
		this.esPadre = esPadre;
	}

	public void setIdPadre(Catalogo idPadre) {
		this.idPadre = idPadre;
	}

	public Catalogo getIdPadre() {
		return idPadre;
	}

	public void setPadre(Catalogo idPadre) {
		this.idPadre = idPadre;
	}

	public List<Catalogo> getHijos() {
		return hijos;
	}

	public void setHijos(List<Catalogo> hijos) {
		this.hijos = hijos;
	}

	public String getUsuarioCreacion() {
		return usuarioCreacion;
	}

	public void setUsuarioCreacion(String usuarioCreacion) {
		this.usuarioCreacion = usuarioCreacion;
	}

	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getUsuarioModificacion() {
		return usuarioModificacion;
	}

	public void setUsuarioModificacion(String usuarioModificacion) {
		this.usuarioModificacion = usuarioModificacion;
	}

	public LocalDateTime getFechaModificacion() {
		return fechaModificacion;
	}

	public void setFechaModificacion(LocalDateTime fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

}
