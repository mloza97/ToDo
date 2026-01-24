package com.solutions.todo.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.solutions.todo.dao.ICatalogoDao;
import com.solutions.todo.models.Catalogo;
import com.solutions.todo.service.ICatalogoService;


@Service("catalogoService")
public class CatalogoServiceImpl implements ICatalogoService{

	private static final Logger LOGGER = Logger.getLogger(CatalogoServiceImpl.class);

	@Autowired
	ICatalogoDao catalogoDao;

	@Override
	public List<Catalogo> catalogoTree() throws Exception {
		try {
			return catalogoDao.catalogoTree();
		} catch (Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + CatalogoServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "catalogoTree" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );
			throw e;
		}
	}
	
	@Override
	public List<Catalogo> catalogoTreePadre(Long idPadre) throws Exception {
		try {
			return catalogoDao.catalogoTreePadre(idPadre);
		} catch (Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + CatalogoServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "catalogoTreePadre" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );
			throw e;
		}
	}
	
	/**
	 * Bloque de validacion de parametros de entrada para el catalogo.
	 */
	@Override
	@Transactional(readOnly = true)
	public String validar(Catalogo catalogo) {
		// Validar que no se repita la clave en mas de un catalogo
		if(catalogo.getClave() != null) {
			if(catalogoDao.existeClave(catalogo.getClave()) > 0 ) {
				return "Ya existe un registro con la misma clave.";
			}
		}
		/**
		 *  Si el registro pertenece a un grupo
		 *  Se valida que venga el id del grupo al que pertenece
		 */
		if(!catalogo.getEsPadre()) {
			if(catalogo.getIdPadre() == null ) {
				return "Debes de agregar un idPadre.";
			}
		} else {
			if(catalogo.getTipo() == null ) {
				return "Debes de agregar a que tipo pertenece el catalogo.";
			}
		}
		
		return "Exito";
	}
	
	/**
	 * Metodo para obtener catalogo por id
	 */
	@Override
	public Catalogo obtenerCatalogoID(Integer id) throws Exception {
		try {
			return catalogoDao.findById(id).orElse(null);
		}catch(Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + CatalogoServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "obtenerCatalogoID" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );
			throw e;
		}
	}
	
	/**
	 * Metodo que permite guardar un Catalogo
	 */
	@Override
	public Catalogo guardarCatalogo(Catalogo catalogo) throws Exception {
		LocalDateTime ahora = null;
		try {
			ahora = LocalDateTime.now();

			catalogo.setUsuarioCreacion((catalogo.getUsuarioCreacion() == null || catalogo.getUsuarioCreacion().equals(null)) ? "System" : catalogo.getUsuarioCreacion());
			catalogo.setFechaCreacion(ahora);

			return catalogoDao.save(catalogo);
		}catch(Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + CatalogoServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "guardarCatalogo" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );

			throw e;
		} finally {
			ahora = null;
		}
	}
	
	/**
	 * Metodo que permite modificar un Catalogo
	 */
	@Override
	public Catalogo modificarCatalogo(Catalogo Catalogo) throws Exception {
		LocalDateTime ahora = null;
		try {
			ahora = LocalDateTime.now();

			Catalogo.setFechaModificacion(ahora);
			Catalogo.setUsuarioModificacion((Catalogo.getUsuarioModificacion() == null || Catalogo.getUsuarioModificacion().equals(null)) ? "System" : Catalogo.getUsuarioModificacion());

			return catalogoDao.save(Catalogo);
		}catch(Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + CatalogoServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "modificarCatalogo" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );

			throw e;
		} finally {
			ahora = null;
		}
	}
	
	/**
	 * Metodo para obtener catalogo sea padre o no
	 * @Param esPadre | True = va a buscar los padres | False = va a buscar los no padres
	 * @Param idCatalogo = id del registro
	 */
	@Override
	public Catalogo catalogoPadreONo(Boolean esPadre, Long idCatalogo) throws Exception {
		try {
			return catalogoDao.catalogoPadreONo(esPadre, idCatalogo);
		}catch(Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + CatalogoServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "catalogoPadreONo" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );
			throw e;
		}
	}
	
	/**
	 * Metodo para obtener catalogo por gerarquia sea padre o no
	 * @Param True = va a buscar los padres | false = va a buscar los no padres
	 */
	@Override
	public List<Catalogo> lCatalogoGerarquia(Boolean esPadre) throws Exception {
		try {
			return catalogoDao.lCatalogoGerarquia(esPadre);
		}catch(Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + CatalogoServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "lCatalogoGerarquia" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );
			throw e;
		}
	}
	
}
