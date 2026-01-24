package com.solutions.todo.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.solutions.todo.models.Catalogo;
import com.solutions.todo.dto.CatalogoDTO;
import com.solutions.todo.service.ICatalogoService;
import com.solutions.todo.utils.UtilitisService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping("/catalogo")
//@Api( tags = "Api para la gestion Catalogo")
public class CatalogoController {

	/**
	 * Constante de JSON
	 */
	private static final String JSON_PROD_CONS = "application/json;charset=UTF-8";

	// Constante de LOGGER
	private static final Logger LOGGER = Logger.getLogger(CatalogoController.class);

	@Autowired
	ICatalogoService catalogoService;
	
	@Autowired
	UtilitisService genericMapperService;

	@Operation(summary = "Api que obtiene el catalogo en forma de arbol.")
	@GetMapping("/catalogoTree")
	public ResponseEntity<?> catalogoTree() {

		List<Catalogo> lCatalogo 		= null;
		Map<String, Object> response 	= null;
		HttpStatus httpStatus			= null;

		try {
			response = new HashMap<>();
			lCatalogo = new ArrayList<Catalogo>();

			lCatalogo = catalogoService.catalogoTree();

			if(lCatalogo != null) {
				response.put("mensaje", "Exitoso.");
				response.put("catalogoTree", lCatalogo);
				httpStatus = HttpStatus.OK;
			} else {
				response.put("mensaje", "No hay registros en base de datos.");
				response.put("catalogoTree", lCatalogo);
				httpStatus = HttpStatus.NOT_FOUND;
			}

			return new ResponseEntity<>(response, httpStatus);

		} catch(Exception e) {
			LOGGER.error("ERROR UBICACION    :" + CatalogoController.class.getCanonicalName());
			LOGGER.error("ERROR METODO       :" + "catalogoTree()");
			LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
			LOGGER.error("ERROR DESCRIPCION  :", e);

			response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
			response.put("error", e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			response 	= null;
			lCatalogo  	= null;
			httpStatus	= null;
		}

	}
	
	@Operation(summary = "Api que obtiene el catalogo en forma de arbol por padre.")
	@GetMapping("/catalogoTree/{idPadre}")
	public ResponseEntity<?> catalogoTreePadre(@PathVariable Long idPadre) {

		List<Catalogo> lCatalogo 		= null;
		Map<String, Object> response 	= null;
		HttpStatus httpStatus			= null;

		try {
			response = new HashMap<>();
			lCatalogo = new ArrayList<Catalogo>();

			lCatalogo = catalogoService.catalogoTreePadre(idPadre);

			if(lCatalogo != null) {
				response.put("mensaje", "Exitoso.");
				response.put("catalogoTree", lCatalogo);
				httpStatus = HttpStatus.OK;
			} else {
				response.put("mensaje", "No hay registros en base de datos.");
				response.put("catalogoTree", lCatalogo);
				httpStatus = HttpStatus.NOT_FOUND;
			}

			return new ResponseEntity<>(response, httpStatus);

		} catch(Exception e) {
			LOGGER.error("ERROR UBICACION    :" + CatalogoController.class.getCanonicalName());
			LOGGER.error("ERROR METODO       :" + "catalogoTree()");
			LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
			LOGGER.error("ERROR DESCRIPCION  :", e);

			response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
			response.put("error", e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			response 	= null;
			lCatalogo  	= null;
			httpStatus	= null;
		}
	}
	
	@Operation(summary = "Api que obtiene el catalogo en forma de gerarquia.")
	@GetMapping("/catalogoGerarquia/{esPadre}")
	public ResponseEntity<?> catalogoGerarquia(@PathVariable Integer esPadre) {
		Boolean	padre					= null;
		List<Catalogo> lCatalogo 		= null;
		Map<String, Object> response 	= null;
		HttpStatus httpStatus			= null;

		try {
			padre = false;
			response = new HashMap<>();
			lCatalogo = new ArrayList<Catalogo>();
			
			if(esPadre == 1) {
				padre = true; 
			}

			lCatalogo = catalogoService.lCatalogoGerarquia(padre);

			if(lCatalogo != null) {
				response.put("mensaje", "Exitoso.");
				response.put("catalogo", lCatalogo);
				httpStatus = HttpStatus.OK;
			} else {
				response.put("mensaje", "No hay registros en base de datos.");
				response.put("catalogo", lCatalogo);
				httpStatus = HttpStatus.NOT_FOUND;
			}

			return new ResponseEntity<>(response, httpStatus);

		} catch(Exception e) {
			LOGGER.error("ERROR UBICACION    :" + CatalogoController.class.getCanonicalName());
			LOGGER.error("ERROR METODO       :" + "catalogoGerarquia()");
			LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
			LOGGER.error("ERROR DESCRIPCION  :", e);

			response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
			response.put("error", e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			padre 		= null;
			response 	= null;
			lCatalogo  	= null;
			httpStatus	= null;
		}

	}
	
	/**
	 * Metodo que agrega un catalogo 
	 * @RequestBody catalogo objeto a guardar
	 * @return ResponseEntity<?> retorna un objeto
	 */
	@Operation(summary = "Api que guarda la informacion de un catalogo.")
	@PostMapping("/guardar")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<?> guardarCatalogo(@Valid @RequestBody CatalogoDTO catalogoRequest, BindingResult result) {

		Catalogo catalogoNuevo 			= null;
		Catalogo catalogo 				= null;
		Catalogo catalogoPadre	 		= null;
		Map<String, Object> response 	= null;
		String validar 					= null;
		List<String> errors 			= null;

		try {
			catalogoNuevo = new Catalogo();
			catalogo = new Catalogo();
			catalogoPadre = new Catalogo();
			response = new HashMap<>();
			validar = null;
			errors 	= new ArrayList<>();

			/////// Validacion de la entidad //////
			if (result.hasErrors()) {

				errors = result.getFieldErrors().stream()
						.map(err -> "El campo '" + err.getField() + "' " + err.getDefaultMessage())
						.collect(Collectors.toList());

				response.put("errors", errors);
				return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
			}
			
			// Mapeamos el DTO a tipo Entidad
			catalogo.setClave(catalogoRequest.getClave());
			catalogo.setNombre(catalogoRequest.getNombre());
			catalogo.setDescripcion(catalogoRequest.getDescripcion());
			catalogo.setEsPadre(catalogoRequest.getEsPadre());
			catalogo.setUsuarioCreacion(catalogoRequest.getUsuarioCreacion());
			
			// Validamos si vamos a registrar un Padre o un hijo
			if(!catalogoRequest.getEsPadre() && catalogoRequest.getIdPadre() != null) {
				// El registro pertenece a un grupo o padre
				catalogoPadre = catalogoService.obtenerCatalogoID(catalogoRequest.getIdPadre().intValue());
				if(catalogoPadre != null) {
					catalogo.setPadre(catalogoPadre);
					catalogo.setTipo(catalogoPadre.getTipo());
				} else {
					response.put("mensaje", "No existe el catalogo padre " + catalogoRequest.getIdPadre().intValue() + ".");
					return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
				}
			} else {
				// El registro sera un grupo o padre
				catalogo.setTipo(catalogoRequest.getTipo());
			}

			// Validamos que cumpla las reglas para poder agregar un registro
			validar = catalogoService.validar(catalogo);
			if (!validar.equals("Exito")) {
				response.put("errors", "'No se puede realizar la peticion porque: '" + validar);
				return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
			}
			

			/* Mandamos el objeto a guardar */
			catalogoNuevo = catalogoService.guardarCatalogo(catalogo);

			/* Construimos el mensaje de respuesta */
			response.put("mensaje", "El catalogo ha sido creada con éxito!");
			response.put("catalogo", catalogoNuevo);

			return new ResponseEntity<>(response, HttpStatus.CREATED);

		} catch (Exception e) {
			LOGGER.error("ERROR UBICACION    :" + CatalogoController.class.getCanonicalName());
			LOGGER.error("ERROR METODO       :" + "guardarCatalogo()");
			LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
			LOGGER.error("ERROR DESCRIPCION  :", e);

			response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
			response.put("error", e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			catalogoNuevo 			= null;
			catalogo 				= null;
			catalogoPadre 			= null;
			response 				= null;
			validar 				= null;
			errors 					= null;
		}
		
	}
		/**
		 * Metodo que modifica la informacion de un Catalogo
		 * @RequestBody catalogo objeto a modificar
		 * @return ResponseEntity<?> retorna un objeto
		 */
		@Operation(summary = "Api que modifica la informacion de un catalogo.")
		@PutMapping("/modificar")
		@ResponseStatus(HttpStatus.OK)
		public ResponseEntity<?> modificarCatalogo(@Valid @RequestBody CatalogoDTO catalogo, BindingResult result) {

			Catalogo catalogoActual 		= null;
			Catalogo catalogoNuevo	 		= null;
			Catalogo catalogoPadre	 		= null;
			Map<String, Object> response 	= null;
			List<String> errors 			= null;

			try {
				catalogoActual = new Catalogo();
				catalogoNuevo = new Catalogo();
				catalogoPadre = new Catalogo();
				response = new HashMap<>();
				errors 	= new ArrayList<>();
				
				/////// Start Block Validation Model //////
				if (result.hasErrors()) {

					errors = result.getFieldErrors().stream()
							.map(err -> "El campo '" + err.getField() + "' " + err.getDefaultMessage())
							.collect(Collectors.toList());

					response.put("errors", errors);
					return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
				}

				/////// End Block Validation Model //////

				// Obtenemos la informacion del catalogo actual, de acuerdo al id
				catalogoActual = catalogoService.obtenerCatalogoID(catalogo.getIdCatalogo());
				
				// Validamos que exista la informacion en bd
				if(catalogoActual == null) {
					response.put("mensaje", "Error: no se pudo editar el catalogo ID: "
							.concat("" + catalogo.getIdCatalogo() + "".concat(" no existe en la base de datos!")));
					return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
				}
				
				// Seteamos la nueva informacion al objeto por la cual se va a actulizar
				if(catalogo.getNombre() != null && !Objects.equals(catalogo.getNombre(), catalogoActual.getNombre())) {
					catalogoActual.setNombre(catalogo.getNombre());
				}
				
				if(catalogo.getDescripcion() != null && !Objects.equals(catalogo.getDescripcion(), catalogoActual.getDescripcion())) {
					catalogoActual.setDescripcion(catalogo.getDescripcion());
				}
				
				// Validamos que exista el idPadre para buscarlo y setear el objeto
				if(catalogo.getIdPadre() != null) {
					catalogoPadre = catalogoService.catalogoPadreONo(true, catalogo.getIdPadre());
					if(catalogoPadre != null) {
						catalogoActual.setPadre(catalogoPadre);
						catalogoActual.setTipo(catalogoPadre.getTipo());
					} else {
						response.put("mensaje", "No existe el catalogo padre " + catalogo.getIdPadre().intValue() + ".");
						return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
					}
					
				}
				if(catalogo.getUsuarioModificacion() != null && !Objects.equals(catalogo.getUsuarioModificacion(), catalogoActual.getUsuarioModificacion())) {
					catalogoActual.setUsuarioModificacion(catalogo.getUsuarioModificacion());
				}
				
				/* Mandamos el objeto a modificar */
				catalogoNuevo = catalogoService.modificarCatalogo(catalogoActual);

				/* Construimos el mensaje de respuesta */
				response.put("mensaje", "El catalogo ha sido modificado con éxito!");
				response.put("catalogo", catalogoNuevo);

				return new ResponseEntity<>(response, HttpStatus.CREATED);

			} catch (Exception e) {
				LOGGER.error("ERROR UBICACION    :" + CatalogoController.class.getCanonicalName());
				LOGGER.error("ERROR METODO       :" + "modificarCatalogo()");
				LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
				LOGGER.error("ERROR DESCRIPCION  :", e);

				response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
				response.put("error", e.getMessage());
				return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
			} finally {
				catalogoActual	= null;
				catalogoNuevo	= null;
				catalogoPadre	= null;
				response 		= null;
				errors 			= null;
			}

		}
		
}
