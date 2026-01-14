package com.solutions.todo.models;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;

/**
 * Clase que define un objeto de base de datos
 * This Class define an object of data base
 */
@Entity
@Table(name = "Clientes")
public class Cliente implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_cliente")
	private int idCliente;

	@NotNull(message = "no puede estar vacio.")
	@Column(name = "nombre", unique = true, nullable = false)
	private String nombre;
	
	@NotNull(message = "no puede estar vacio.")
	@Column(name = "apellido_p", nullable = false)
	private String apellidoP;
	
	@Column(name = "apellido_m")
	private String apellidoM;

	@NotNull(message = "no puede estar vacio.")
	@Column(name = "telefono", nullable = false)
	private String telefono;

	@NotNull(message = "no puede estar vacio.")
	@Column(name = "email", nullable = false)
	private String email;

	@Column(name = "direccion_facturacion")
	private String direccionFacturacion;

	@Column(name = "fecha_registro")
	@Temporal(TemporalType.TIMESTAMP)
	private LocalDateTime fechaRegistro;

	@Column(name = "activo")
	private boolean activo;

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
	 * CONSTRUCTOR EMPTY
	 */
	public Cliente() {
	}

	
	public Cliente(int idCliente, @NotNull(message = "no puede estar vacio.") String nombre,
			@NotNull(message = "no puede estar vacio.") String apellidoP,
			@NotNull(message = "no puede estar vacio.") String telefono,
			@NotNull(message = "no puede estar vacio.") String email, boolean activo) {
		super();
		this.idCliente = idCliente;
		this.nombre = nombre;
		this.apellidoP = apellidoP;
		this.telefono = telefono;
		this.email = email;
		this.activo = activo;
	}

	public int getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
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

	public boolean getActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}


	public String getDireccionFacturacion() {
		return direccionFacturacion;
	}

	public void setDireccionFacturacion(String direccionFacturacion) {
		this.direccionFacturacion = direccionFacturacion;
	}

	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDateTime fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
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
