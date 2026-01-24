package com.solutions.todo.models;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;

/**
 * Clase que define un objeto de base de datos
 * This Class define an object of data base
 */
@Entity
@Table(name = "Empleados")
public class Empleado implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_empleado")
	private int idEmpleado;

	@NotNull(message = "no puede estar vacio.")
	@Column(name = "nombre", nullable = false)
	private String nombre;
	
	@NotNull(message = "no puede estar vacio.")
	@Column(name = "apellido_p", nullable = false)
	private String apellidoP;
	
	@Column(name = "apellido_m")
	private String apellidoM;
	
	@Column(name = "nss")
	private String nss;

	@NotNull(message = "no puede estar vacio.")
	@Column(name = "telefono", nullable = false)
	private String telefono;

	@NotNull(message = "no puede estar vacio.")
	@Column(name = "mail", nullable = false)
	private String email;
	
	@JsonIgnoreProperties({"idCatalogo", "clave", "nombre", "tipo", "hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rol_id")
    private Catalogo idRol;

	@Column(name = "licencia_conducir")
	private Boolean licenciaConducir;
	
	@Column(name = "activo")
	private Boolean activo;	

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

	public Empleado() {
		super();
	}

	public Empleado(int idEmpleado, @NotNull(message = "no puede estar vacio.") String nombre,
			@NotNull(message = "no puede estar vacio.") String apellidoP, String apellidoM, String nss,
			@NotNull(message = "no puede estar vacio.") String telefono,
			@NotNull(message = "no puede estar vacio.") String email, Catalogo idRol, Boolean licenciaConducir,
			boolean activo, String usuarioCreacion, LocalDateTime fechaCreacion, String usuarioModificacion,
			LocalDateTime fechaModificacion) {
		super();
		this.idEmpleado = idEmpleado;
		this.nombre = nombre;
		this.apellidoP = apellidoP;
		this.apellidoM = apellidoM;
		this.nss = nss;
		this.telefono = telefono;
		this.email = email;
		this.idRol = idRol;
		this.licenciaConducir = licenciaConducir;
		this.activo = activo;
		this.usuarioCreacion = usuarioCreacion;
		this.fechaCreacion = fechaCreacion;
		this.usuarioModificacion = usuarioModificacion;
		this.fechaModificacion = fechaModificacion;
	}

	public int getIdEmpleado() {
		return idEmpleado;
	}

	public void setIdEmpleado(int idEmpleado) {
		this.idEmpleado = idEmpleado;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidoP() {
		return apellidoP;
	}

	public void setApellidoP(String apellidoP) {
		this.apellidoP = apellidoP;
	}

	public String getApellidoM() {
		return apellidoM;
	}

	public void setApellidoM(String apellidoM) {
		this.apellidoM = apellidoM;
	}

	public String getNss() {
		return nss;
	}

	public void setNss(String nss) {
		this.nss = nss;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Catalogo getIdRol() {
		return idRol;
	}

	public void setIdRol(Catalogo idRol) {
		this.idRol = idRol;
	}

	public Boolean getLicenciaConducir() {
		return licenciaConducir;
	}

	public void setLicenciaConducir(Boolean licenciaConducir) {
		this.licenciaConducir = licenciaConducir;
	}

	public Boolean isActivo() {
		return activo;
	}

	public void setActivo(Boolean activo) {
		this.activo = activo;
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

}
