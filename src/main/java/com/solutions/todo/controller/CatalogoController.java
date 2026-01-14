package com.solutions.todo.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import com.solutions.todo.service.ICatalogoService;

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

	/**
	 * API que retorna una lista de catalogo sin Filtrar
	 *
	 * @return {@link List<Catalogo>} - Lista con los catalogos
	 */
	//@ApiOperation(value = "Este metodo es usado para obtener una lista de catalogo")
	@GetMapping(path ="/obtenerCatalogo",produces = JSON_PROD_CONS)
	public ResponseEntity<?> obtenerCatalogo(){
		Map<String, Object> response 	= null;
		List<Catalogo> lCatalogo 		= null;
		HttpStatus httpStatus			= null;
		
		try {
			response = new HashMap<>();
			lCatalogo = new ArrayList<>();

			lCatalogo = catalogoService.obtenerCatalogo();

			if(lCatalogo != null || !lCatalogo.isEmpty()) {
				response.put("mensaje", "Lista de Catalogo.");
				response.put("lCatalogo", lCatalogo);
				httpStatus = HttpStatus.OK;
			} else {
				response.put("mensaje", "No hay registros en base de datos.");
				response.put("lCatalogo", lCatalogo);
				httpStatus = HttpStatus.NO_CONTENT;
			}

			return new ResponseEntity<>(response, httpStatus);
		} catch (Exception e) {
			LOGGER.error("ERROR UBICACION    :" + CatalogoController.class.getCanonicalName());
			LOGGER.error("ERROR METODO       :" + "obtenerCatalogo()");
			LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
			LOGGER.error("ERROR DESCRIPCION  :", e);

			response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
			response.put("error", e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			response 	= null;
			lCatalogo 	= null;
			httpStatus	= null;
		}

	}

	@Operation(summary = "Api que obtiene el catalogo en forma de arbol.")
	@GetMapping("/catalogoTree/")
	public ResponseEntity<?> catalogoTree() {

		List<Catalogo> lCatalogo 		= null;
		Map<String, Object> response 	= null;
		HttpStatus httpStatus			= null;

		try {
			response = new HashMap<>();
			lCatalogo = new ArrayList<Catalogo>();

			lCatalogo = catalogoService.catalogoTree(null);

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

			lCatalogo = catalogoService.catalogoTree(idPadre);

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
	
	/**
	 * Metodo que agrega un catalogo 
	 * @RequestBody catalogo objeto a guardar
	 * @return ResponseEntity<?> retorna un objeto
	 */
	@Operation(summary = "Api que guarda la informacion de un catalogo.")
	@PostMapping("/guardar")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<?> guardarCatalogo(@Valid @RequestBody Catalogo catalogo, BindingResult result) {

		Catalogo catalogoNuevo 			= null;
		Map<String, Object> response 	= null;
		String validar 					= null;
		List<String> errors 			= null;

		try {
			catalogoNuevo = new Catalogo();
			response = new HashMap<>();
			validar = null;
			errors 	= new ArrayList<>();

			/////// Start Block Validation Model //////
			if (result.hasErrors()) {

				errors = result.getFieldErrors().stream()
						.map(err -> "El campo '" + err.getField() + "' " + err.getDefaultMessage())
						.collect(Collectors.toList());

				response.put("errors", errors);
				return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
			}

			validar = catalogoService.validar(catalogo);
			if (!validar.equals("Exito")) {
				response.put("errors", "'No se puede realizar la peticion porque: '" + validar);
				return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
			}
			/////// End Block Validation Model //////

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
		@PutMapping("/modificar/{id}")
		@ResponseStatus(HttpStatus.OK)
		public ResponseEntity<?> modificarCatalogo(@Valid @RequestBody Catalogo catalogo, BindingResult result, @PathVariable int id) {

			Catalogo catalogoActual 			= null;
			Catalogo catalogoNuevo	 		= null;
			Map<String, Object> response 	= null;
			String validar 					= null;
			List<String> errors 			= null;

			try {
				catalogoActual = new Catalogo();
				catalogoNuevo = new Catalogo();
				response = new HashMap<>();
				errors 	= new ArrayList<>();
				validar = null;

				// Obtenemos la informacion del catalogo actual, de acuerdo al id
				catalogoActual = catalogoService.obtenerCatalogoID(id);
				
				if(catalogoActual == null) {
					response.put("mensaje", "Error: no se pudo editar el catalogo ID: "
							.concat("" + id + "".concat(" no existe en la base de datos!")));
					return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
				}
				
				if(catalogo.getNombre() != null) {
					catalogoActual.setNombre(catalogo.getNombre());
				}
				if(catalogo.getDescripcion() != null) {
					catalogoActual.setDescripcion(catalogo.getDescripcion());
				}
				if(catalogo.getClave() != null) {
					catalogoActual.setClave(catalogo.getClave());
				}
				if(catalogo.getPadre() != null) {
					catalogoActual.setPadre(catalogo.getPadre());
				}
				if(catalogo.getUsuarioModificacion() != null) {
					catalogoActual.setUsuarioModificacion(catalogo.getUsuarioModificacion());
				}
				
				
			    /////// Start Block Validation Model //////
				if (result.hasErrors()) {

					errors = result.getFieldErrors().stream()
							.map(err -> "El campo '" + err.getField() + "' " + err.getDefaultMessage())
							.collect(Collectors.toList());

					response.put("errors", errors);
					return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
				}

				validar = catalogoService.validar(catalogoActual);
				
				if (!validar.equals("Exito")) {
					response.put("errors", "'No se puede realizar la peticion porque: '" + validar);
					return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
				}
				/////// Block Validation Model //////
				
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
				response 		= null;
				validar 		= null;
				errors 			= null;
			}

		}
		
}
