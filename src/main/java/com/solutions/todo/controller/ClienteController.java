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

import com.solutions.todo.models.Cliente;
import com.solutions.todo.service.IClienteService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping("/clientes")
public class ClienteController {
	/**
	 * Constante de JSON
	 */
	private static final String JSON_PROD_CONS = "application/json;charset=UTF-8";

	// Constante de LOGGER
	private static final Logger LOGGER = Logger.getLogger(ClienteController.class);

	@Autowired
	private IClienteService clientesService;

	@Operation(summary = "Api que obtiene clientes por id.")
	@GetMapping("/obtenerCliente/{id}")
	public ResponseEntity<?> obtenerClienteID(@PathVariable Integer id) {

		Cliente cliente 				= null;
		Map<String, Object> response 	= null;
		HttpStatus httpStatus			= null;

		try {
			response = new HashMap<>();
			cliente = new Cliente();

			cliente = clientesService.obtenerClienteID(id);

			if(cliente != null) {
				response.put("mensaje", "Exitoso.");
				response.put("cliente", cliente);
				httpStatus = HttpStatus.OK;
			} else {
				response.put("mensaje", "No hay registros en base de datos.");
				response.put("cliente", cliente);
				httpStatus = HttpStatus.NOT_FOUND;
			}

			return new ResponseEntity<>(response, httpStatus);

		} catch(Exception e) {
			LOGGER.error("ERROR UBICACION    :" + ClienteController.class.getCanonicalName());
			LOGGER.error("ERROR METODO       :" + "obtenerClienteID()");
			LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
			LOGGER.error("ERROR DESCRIPCION  :", e);

			response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
			response.put("error", e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			response 	= null;
			cliente 	= null;
			httpStatus	= null;
		}

	}


	/**
	 * API que retorna una lista de clientes sin Filtrar
	 *
	 * @return {@link List<Clientes>} - Lista con los clientes del sistema
	 */
	@Operation(summary = "Api que obtiene un listado de clientes.")
	@GetMapping(path ="/obtenerClientes",produces = JSON_PROD_CONS)
	public ResponseEntity<?> obtenerClientes(){
		Map<String, Object> response 	= null;
		List<Cliente> lClientes 		= null;
		HttpStatus httpStatus			= null;
		
		try {
			response = new HashMap<>();
			lClientes = new ArrayList<>();

			lClientes = clientesService.obtenerClientes();

			if(lClientes != null || !lClientes.isEmpty()) {
				response.put("mensaje", "Lista de Clientes.");
				response.put("lClientes", lClientes);
				httpStatus = HttpStatus.OK;
			} else {
				response.put("mensaje", "No hay registros en base de datos.");
				response.put("lClientes", lClientes);
				httpStatus = HttpStatus.NO_CONTENT;
			}

			return new ResponseEntity<>(response, httpStatus);
		} catch (Exception e) {
			LOGGER.error("ERROR UBICACION    :" + ClienteController.class.getCanonicalName());
			LOGGER.error("ERROR METODO       :" + "obtenerClientes()");
			LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
			LOGGER.error("ERROR DESCRIPCION  :", e);

			response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
			response.put("error", e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			response 	= null;
			lClientes 	= null;
			httpStatus	= null;
		}

	}

	/**
	 * Metodo que agrega un Cliente con su parametros
	 * @RequestBody cliente objeto a guardar
	 * @return ResponseEntity<?> retorna un objeto
	 */
	@Operation(summary = "Api que guarda la informacion de un cliente.")
	@PostMapping("/guardar")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<?> guardarCliente(@Valid @RequestBody Cliente cliente, BindingResult result) {

		Cliente clienteNuevo 			= null;
		Map<String, Object> response 	= null;
		String validar 					= null;
		List<String> errors 			= null;

		try {
			clienteNuevo = new Cliente();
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

			validar = clientesService.validar(cliente, null, 1);
			if (!validar.equals("Exito")) {
				response.put("errors", "'No se puede realizar la peticion porque: '" + validar);
				return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
			}
			/////// End Block Validation Model //////

			/* Mandamos el objeto a guardar */
			clienteNuevo = clientesService.guardarCliente(cliente);

			/* Construimos el mensaje de respuesta */
			response.put("mensaje", "El cliente ha sido creada con éxito!");
			response.put("cliente", clienteNuevo);

			return new ResponseEntity<>(response, HttpStatus.CREATED);

		} catch (Exception e) {
			LOGGER.error("ERROR UBICACION    :" + ClienteController.class.getCanonicalName());
			LOGGER.error("ERROR METODO       :" + "guardarCliente()");
			LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
			LOGGER.error("ERROR DESCRIPCION  :", e);

			response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
			response.put("error", e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			clienteNuevo 			= null;
			response 				= null;
			validar 				= null;
			errors 					= null;
		}
		
	}
		/**
		 * Metodo que modifica la informacion de un Cliente
		 * @RequestBody cliente objeto a modificar
		 * @return ResponseEntity<?> retorna un objeto
		 */
		@Operation(summary = "Api que modifica la informacion de un cliente.")
		@PutMapping("/modificar/{id}")
		@ResponseStatus(HttpStatus.OK)
		public ResponseEntity<?> modificarCliente(@Valid @RequestBody Cliente cliente, BindingResult result, @PathVariable int id) {

			Cliente clienteActual 			= null;
			Cliente clienteNuevo	 		= null;
			Cliente clienteAnt		 		= null;
			Map<String, Object> response 	= null;
			String validar 					= null;
			List<String> errors 			= null;
			Boolean valido					= null; 

			try {
				clienteActual = new Cliente();
				clienteNuevo = new Cliente();
				clienteAnt = new Cliente();
				response = new HashMap<>();
				errors 	= new ArrayList<>();
				validar = null;
				valido = false;

				// Obtenemos la informacion del cliente actual, de acuerdo al id
				clienteActual = clientesService.obtenerClienteID(id);
				
				// Guardamos el clienteActual en clienteAnt por si se ocupa, ya que el clienteActual se actualizara el objeto
				clienteAnt = clienteActual;
				
				if(clienteActual == null) {
					response.put("mensaje", "Error: no se pudo editar el cliente ID: "
							.concat("" + id + "".concat(" no existe en la base de datos!")));
					return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
				}
				
				if(cliente.getNombre() != null && !Objects.equals(cliente.getNombre(), clienteActual.getNombre())) {
					clienteActual.setNombre(cliente.getNombre());
				}
				if(cliente.getApellidoP() != null && !Objects.equals(cliente.getApellidoP(), clienteActual.getApellidoP())) {
					clienteActual.setApellidoP(cliente.getApellidoP());
				}
				if(cliente.getDireccionFacturacion() != null && !Objects.equals(cliente.getDireccionFacturacion(), clienteActual.getDireccionFacturacion())) {
					clienteActual.setDireccionFacturacion(cliente.getDireccionFacturacion()); 
				} else {
					response.put("mensaje", "'El cliente debe de tener una direccion de facturacion.'");
					return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
				}
				if(cliente.getTelefono() != null && !Objects.equals(cliente.getTelefono(), clienteActual.getTelefono())) {
					clienteActual.setTelefono(cliente.getTelefono());
					valido = true; 
				}
				if(cliente.getEmail() != null && !Objects.equals(cliente.getEmail(), clienteActual.getEmail())) {
					clienteActual.setEmail(cliente.getEmail());
					valido = true; 
				}
				if(cliente.getUsuarioModificacion() != null && !Objects.equals(cliente.getUsuarioModificacion(), clienteActual.getUsuarioModificacion())) {
					clienteActual.setUsuarioModificacion(cliente.getUsuarioModificacion());
				}
				if(cliente.getActivo() != null && !Objects.equals(cliente.getActivo(), clienteActual.getActivo())) {
					clienteActual.setActivo(cliente.getActivo());
				}
				
			    /////// Start Block Validation Model //////
				if (result.hasErrors()) {

					errors = result.getFieldErrors().stream()
							.map(err -> "El campo '" + err.getField() + "' " + err.getDefaultMessage())
							.collect(Collectors.toList());

					response.put("errors", errors);
					return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
				}
				
				if(valido) {
					validar = clientesService.validar(clienteActual, clienteAnt, 2);
					
					if (!validar.equals("Exito")) {
						response.put("errors", "'No se puede realizar la peticion porque: '" + validar);
						return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
					}
				}
				/////// Block Validation Model //////
				
				/* Mandamos el objeto a modificar */
				clienteNuevo = clientesService.modificarCliente(clienteActual);

				/* Construimos el mensaje de respuesta */
				response.put("mensaje", "El cliente ha sido modificado con éxito!");
				response.put("cliente", clienteNuevo);

				return new ResponseEntity<>(response, HttpStatus.CREATED);

			} catch (Exception e) {
				LOGGER.error("ERROR UBICACION    :" + ClienteController.class.getCanonicalName());
				LOGGER.error("ERROR METODO       :" + "modificarCliente()");
				LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
				LOGGER.error("ERROR DESCRIPCION  :", e);

				response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
				response.put("error", e.getMessage());
				return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
			} finally {
				clienteActual	= null;
				clienteNuevo	= null;
				clienteAnt 		= null;
				response 		= null;
				validar 		= null;
				errors 			= null;
				valido			= null;
			}

		}
		
}
