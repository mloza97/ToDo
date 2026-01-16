package com.solutions.todo.dto;

import java.io.Serializable;

import jakarta.validation.constraints.NotNull;

public class CatalogoRequest implements Serializable{
	
	private static final long serialVersionUID = -1305635211184884789L;
	
	private int idCatalogo;
	@NotNull(message = "no puede estar vacio.")
	private String nombre;
	@NotNull(message = "no puede estar vacio.")
    private String descripcion;
	@NotNull(message = "no puede estar vacio.")
    private String clave;
	@NotNull(message = "no puede estar vacio.")
	private String tipo;
	private Boolean esPadre;
    private Long idPadre;
    private String usuarioCreacion;
    private String usuarioModificacion;
    
    public CatalogoRequest() {
    	
    };
    
	public CatalogoRequest(String nombre, String descripcion, String clave, Boolean esPadre, Long idPadre, String usuarioCreacion) {
		
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.clave = clave;
		this.esPadre = esPadre;
		this.idPadre = idPadre;
		this.usuarioCreacion = usuarioCreacion;
	}
	
	public CatalogoRequest(int idCatalogo, String nombre, String descripcion, String clave, Boolean esPadre, Long idPadre, String usuarioModificacion) {
		this.idCatalogo = idCatalogo;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.clave = clave;
		this.esPadre = esPadre;
		this.idPadre = idPadre;
		this.usuarioModificacion = usuarioModificacion;
	}
	
	public int getIdCatalogo() {
		return idCatalogo;
	}

	public void setIdCatalogo(int idCatalogo) {
		this.idCatalogo = idCatalogo;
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

	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

	public Boolean getEsPadre() {
		return esPadre;
	}

	public void setEsPadre(Boolean esPadre) {
		this.esPadre = esPadre;
	}

	public Long getIdPadre() {
		return idPadre;
	}

	public void setIdPadre(Long idPadre) {
		this.idPadre = idPadre;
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

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
    
    
}
