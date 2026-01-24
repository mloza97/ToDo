package com.solutions.todo.service;

import java.util.List;

import com.solutions.todo.models.Catalogo;

public interface ICatalogoService {
	List<Catalogo> catalogoTree() throws Exception;
	List<Catalogo> catalogoTreePadre(Long idPadre) throws Exception;
	String validar(Catalogo catalogo);
	Catalogo obtenerCatalogoID(Integer id) throws Exception;
	Catalogo guardarCatalogo(Catalogo catalogo) throws Exception;
	Catalogo modificarCatalogo(Catalogo catalogo) throws Exception;
	Catalogo catalogoPadreONo(Boolean esPadre, Long idCatalogo) throws Exception;
	List<Catalogo> lCatalogoGerarquia(Boolean esPadre) throws Exception;
	
}
