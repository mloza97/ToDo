package com.solutions.todo.service;

import java.util.List;

import com.solutions.todo.models.Catalogo;

public interface ICatalogoService {
	List<Catalogo> obtenerCatalogo() throws Exception;
	List<Catalogo> catalogoTree(Long idPadre) throws Exception;
	String validar(Catalogo catalogo);
	Catalogo obtenerCatalogoID(Integer id) throws Exception;
	Catalogo guardarCatalogo(Catalogo catalogo) throws Exception;
	Catalogo modificarCatalogo(Catalogo catalogo) throws Exception;
	
}
