package com.solutions.todo.dto;

import java.io.Serializable;

import jakarta.validation.constraints.NotNull;

public class EmpleadoDTO implements Serializable{

	private static final long serialVersionUID = -5837978744185173671L;
	
	private int idEmpleado;
	@NotNull(message = "no puede estar vacio.")
	private String nombre;
	@NotNull(message = "no puede estar vacio.")
	private String apellidoP;
	private String apellidoM;
	private String nss;
	@NotNull(message = "no puede estar vacio.")
	private String telefono;
	@NotNull(message = "no puede estar vacio.")
	private String email;
    private Long idRol;
	private Boolean licenciaConducir;
	private boolean activo;	
	private String usuarioCreacion;
	private String usuarioModificacion;
	
	public EmpleadoDTO() {
		
	}
	
	/**
	 * Constructor para agregar
	 * @param nombre
	 * @param apellidoP
	 * @param apellidoM
	 * @param nss
	 * @param telefono
	 * @param email
	 * @param idRol
	 * @param licenciaConducir
	 * @param activo
	 * @param usuarioCreacion
	 */
	public EmpleadoDTO(@NotNull(message = "no puede estar vacio.") String nombre,
			@NotNull(message = "no puede estar vacio.") String apellidoP, String apellidoM, String nss,
			@NotNull(message = "no puede estar vacio.") String telefono,
			@NotNull(message = "no puede estar vacio.") String email, Long idRol, Boolean licenciaConducir,
			boolean activo, String usuarioCreacion) {
		super();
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
	}
	
	
	/**
	 * Constructor para modificar
	 * @param idEmpleado
	 * @param nombre
	 * @param apellidoP
	 * @param apellidoM
	 * @param nss
	 * @param telefono
	 * @param email
	 * @param idRol
	 * @param licenciaConducir
	 * @param activo
	 * @param usuarioModificacion
	 */
	public EmpleadoDTO(int idEmpleado, @NotNull(message = "no puede estar vacio.") String nombre,
			@NotNull(message = "no puede estar vacio.") String apellidoP, String apellidoM, String nss,
			@NotNull(message = "no puede estar vacio.") String telefono,
			@NotNull(message = "no puede estar vacio.") String email, Long idRol, Boolean licenciaConducir,
			boolean activo, String usuarioModificacion) {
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
		this.usuarioModificacion = usuarioModificacion;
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
	public Long getIdRol() {
		return idRol;
	}
	public void setIdRol(Long idRol) {
		this.idRol = idRol;
	}
	public Boolean getLicenciaConducir() {
		return licenciaConducir;
	}
	public void setLicenciaConducir(Boolean licenciaConducir) {
		this.licenciaConducir = licenciaConducir;
	}
	public boolean isActivo() {
		return activo;
	}
	public void setActivo(boolean activo) {
		this.activo = activo;
	}
	public String getUsuarioCreacion() {
		return usuarioCreacion;
	}
	public void setUsuarioCreacion(String usuarioCreacion) {
		this.usuarioCreacion = usuarioCreacion;
	}
	public String getUsuarioModificacion() {
		return usuarioModificacion;
	}
	public void setUsuarioModificacion(String usuarioModificacion) {
		this.usuarioModificacion = usuarioModificacion;
	}

}
