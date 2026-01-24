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
import com.solutions.todo.models.Empleado;
import com.solutions.todo.service.IEmpleadoService;
import com.solutions.todo.service.ICatalogoService;
import com.solutions.todo.dto.EmpleadoDTO;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@CrossOrigin("*")
@RequestMapping("/empleados")
public class EmpleadoController {
	/**
	 * Constante de JSON
	 */
	private static final String JSON_PROD_CONS = "application/json;charset=UTF-8";

	// Constante de LOGGER
	private static final Logger LOGGER = Logger.getLogger(CatalogoController.class);

	@Autowired
	private IEmpleadoService empleadosService;
	
	@Autowired
	private ICatalogoService catalogoService;

	@Operation(summary = "Api que obtiene empleados por id.")
	@GetMapping("/obtenerEmpleado/{id}")
	public ResponseEntity<?> obtenerEmpleadoID(@PathVariable Integer id) {

		Empleado empleado 				= null;
		Map<String, Object> response 	= null;
		HttpStatus httpStatus 			= null;

		try {
			response = new HashMap<>();
			empleado = new Empleado();

			empleado = empleadosService.obtenerEmpleadoID(id);

			if (empleado != null) {
				response.put("mensaje", "Exitoso.");
				response.put("empleado", empleado);
				httpStatus = HttpStatus.OK;
			} else {
				response.put("mensaje", "No hay registros en base de datos.");
				response.put("empleado", empleado);
				httpStatus = HttpStatus.NOT_FOUND;
			}

			return new ResponseEntity<>(response, httpStatus);

		} catch (Exception e) {
			LOGGER.error("ERROR UBICACION    :" + EmpleadoController.class.getCanonicalName());
			LOGGER.error("ERROR METODO       :" + "obtenerEmpleadoID()");
			LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
			LOGGER.error("ERROR DESCRIPCION  :", e);

			response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
			response.put("error", e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			response 	= null;
			empleado 	= null;
			httpStatus 	= null;
		}

	}

	/**
	 * API que retorna una lista de empleados sin Filtrar
	 *
	 * @return {@link List<Empleados>} - Lista con los empleados del sistema
	 */
	@Operation(summary = "Api que obtiene un listado de empleados.")
	@GetMapping(path = "/obtenerEmpleados", produces = JSON_PROD_CONS)
	public ResponseEntity<?> obtenerEmpleados() {
		Map<String, Object> response 	= null;
		List<Empleado> lEmpleados 		= null;
		HttpStatus httpStatus 			= null;

		try {
			response = new HashMap<>();
			lEmpleados = new ArrayList<>();

			lEmpleados = empleadosService.obtenerEmpleados();

			if (lEmpleados != null || !lEmpleados.isEmpty()) {
				response.put("mensaje", "Lista de Empleados.");
				response.put("lEmpleados", lEmpleados);
				httpStatus = HttpStatus.OK;
			} else {
				response.put("mensaje", "No hay registros en base de datos.");
				response.put("lEmpleados", lEmpleados);
				httpStatus = HttpStatus.NO_CONTENT;
			}

			return new ResponseEntity<>(response, httpStatus);
		} catch (Exception e) {
			LOGGER.error("ERROR UBICACION    :" + EmpleadoController.class.getCanonicalName());
			LOGGER.error("ERROR METODO       :" + "obtenerEmpleados()");
			LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
			LOGGER.error("ERROR DESCRIPCION  :", e);

			response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
			response.put("error", e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			response 	= null;
			lEmpleados 	= null;
			httpStatus 	= null;
		}

	}

	/**
	 * Metodo que agrega un Empleado con su parametros
	 * 
	 * @RequestBody empleado objeto a guardar
	 * @return ResponseEntity<?> retorna un objeto
	 */
	@Operation(summary = "Api que guarda la informacion de un empleado.")
	@PostMapping("/guardar")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<?> guardarEmpleado(@Valid @RequestBody EmpleadoDTO empleadoDTO, BindingResult result) {
		Empleado empleado 				= null;
		Empleado empleadoNuevo 			= null;
		Catalogo rol			 		= null;
		Map<String, Object> response 	= null;
		String validar 					= null;
		List<String> errors 			= null;

		try {
			empleado = new Empleado();
			empleadoNuevo = new Empleado();
			rol = new Catalogo();
			response = new HashMap<>();
			validar = null;
			errors = new ArrayList<>();

			/////// Start Block Validation Model //////
			if (result.hasErrors()) {

				errors = result.getFieldErrors().stream()
						.map(err -> "El campo '" + err.getField() + "' " + err.getDefaultMessage())
						.collect(Collectors.toList());

				response.put("errors", errors);
				return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
			}

			// Mapeamos la informacion del dto a la Entity
			empleado.setNombre(empleadoDTO.getNombre());
			empleado.setApellidoP(empleadoDTO.getApellidoP());
			empleado.setApellidoM(empleadoDTO.getApellidoM());
			empleado.setNss(empleadoDTO.getNss());
			empleado.setTelefono(empleadoDTO.getTelefono());
			empleado.setEmail(empleadoDTO.getEmail());
			empleado.setLicenciaConducir(empleadoDTO.getLicenciaConducir());
			empleado.setActivo(empleadoDTO.isActivo());
			empleado.setUsuarioCreacion(empleadoDTO.getUsuarioCreacion());
			
			if(empleadoDTO.getIdRol() != null) {
				rol = catalogoService.obtenerCatalogoID(empleadoDTO.getIdRol().intValue());
				
				if(rol != null) {
					empleado.setIdRol(rol);
				} else {
					response.put("mensaje", "No existe el catalogo " + empleadoDTO.getIdRol().intValue() + ".");
					return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
				}
			}
			
			// Validamos con las reglas internas para agregar un empleado
			validar = empleadosService.validar(empleado, null, 1);
			if (!validar.equals("Exito")) {
				response.put("errors", "'No se puede realizar la peticion porque: '" + validar);
				return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
			}

			/* Mandamos el objeto a guardar */
			empleadoNuevo = empleadosService.guardarEmpleado(empleado);

			/* Construimos el mensaje de respuesta */
			response.put("mensaje", "El empleado ha sido creada con éxito!");
			response.put("empleado", empleadoNuevo);

			return new ResponseEntity<>(response, HttpStatus.CREATED);

		} catch (Exception e) {
			LOGGER.error("ERROR UBICACION    :" + EmpleadoController.class.getCanonicalName());
			LOGGER.error("ERROR METODO       :" + "guardarEmpleado()");
			LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
			LOGGER.error("ERROR DESCRIPCION  :", e);

			response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
			response.put("error", e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			empleado 		= null;
			empleadoNuevo 	= null;
			rol			 	= null;
			response 		= null;
			validar 		= null;
			errors 			= null;
		}

	}

	/**
	 * Metodo que modifica la informacion de un Empleado
	 * 
	 * @RequestBody empleado objeto a modificar
	 * @return ResponseEntity<?> retorna un objeto
	 */
	@Operation(summary = "Api que modifica la informacion de un empleado.")
	@PutMapping("/modificar")
	@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<?> modificarEmpleado(@Valid @RequestBody EmpleadoDTO empleado, BindingResult result) {
		
		Empleado empleadoActual 		= null;
		Empleado empleadoNuevo 			= null;
		Empleado empleadoAnt 			= null;
		Map<String, Object> response 	= null;
		String validar 					= null;
		List<String> errors 			= null;
		Boolean valido					= null; 

		try {
			empleadoActual = new Empleado();
			empleadoNuevo = new Empleado();
			empleadoAnt = new Empleado();
			response = new HashMap<>();
			errors = new ArrayList<>();
			validar = null;
			valido = false;

			// Obtenemos la informacion del empleado actual, de acuerdo al id
			empleadoActual = empleadosService.obtenerEmpleadoID(empleado.getIdEmpleado());
			// Guardamos el empleadoActual en empleadoAnt por si se ocupa, ya que el empleadoActual se actualizara el objeto
			empleadoAnt = empleadoActual;
			// Validamos que exista el empleado
			if (empleadoActual == null) {
				response.put("mensaje", "Error: no se pudo editar el empleado ID: "
						.concat("" + empleado.getIdEmpleado() + "".concat(" no existe en la base de datos!")));
				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
			}

			// Mapeamos la informacion del dto al entity
			if (empleado.getNombre() != null && !Objects.equals(empleado.getNombre(), empleadoActual.getNombre())) {
				empleadoActual.setNombre(empleado.getNombre());
			}
			if (empleado.getApellidoP() != null && !Objects.equals(empleado.getApellidoP(), empleadoActual.getApellidoP())) {
				empleadoActual.setApellidoP(empleado.getApellidoP());
			}
			if (empleado.getApellidoM() != null && !Objects.equals(empleado.getApellidoM(), empleadoActual.getApellidoM())) {
				empleadoActual.setApellidoM(empleado.getApellidoM());
			}
			if (empleado.getNss() != null && !Objects.equals(empleado.getNss(), empleadoActual.getNss())) {
				empleadoActual.setNss(empleado.getNss());
			}
			if (empleado.getTelefono() != null && !Objects.equals(empleado.getTelefono(), empleadoActual.getTelefono())) {
				empleadoActual.setTelefono(empleado.getTelefono());
				valido = true;
			}
			if (empleado.getEmail() != null && !Objects.equals(empleado.getEmail(), empleadoActual.getEmail())) {
				empleadoActual.setEmail(empleado.getEmail());
				valido = true;
			}
			if(empleado.getLicenciaConducir() != null && !Objects.equals(empleado.getLicenciaConducir(), empleadoActual.getLicenciaConducir())) {
				empleadoActual.setLicenciaConducir(empleado.getLicenciaConducir());
			}
			
			if(empleado.isActivo() != null && !Objects.equals(empleado.isActivo(), empleadoActual.isActivo()))
			empleadoActual.setActivo(empleado.isActivo());
			
			if (empleado.getUsuarioModificacion() != null && !Objects.equals(empleado.getUsuarioModificacion(), empleadoActual.getUsuarioModificacion())) {
				empleadoActual.setUsuarioModificacion(empleado.getUsuarioModificacion());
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
				validar = empleadosService.validar(empleadoActual, empleadoAnt, 2);
	
				if (!validar.equals("Exito")) {
					response.put("errors", "'No se puede realizar la peticion porque: '" + validar);
					return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
				}
			}

			/* Mandamos el objeto a modificar */
			empleadoNuevo = empleadosService.modificarEmpleado(empleadoActual);

			/* Construimos el mensaje de respuesta */
			response.put("mensaje", "El empleado ha sido modificado con éxito!");
			response.put("empleado", empleadoNuevo);

			return new ResponseEntity<>(response, HttpStatus.CREATED);

		} catch (Exception e) {
			LOGGER.error("ERROR UBICACION    :" + EmpleadoController.class.getCanonicalName());
			LOGGER.error("ERROR METODO       :" + "modificarEmpleado()");
			LOGGER.error("ERROR MENSAJE      :" + e.getMessage());
			LOGGER.error("ERROR DESCRIPCION  :", e);

			response.put("mensaje", "Error al hacer la peticion con el servidor, intentelo de nuevo más tarde.");
			response.put("error", e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		} finally {
			empleadoActual 	= null;
			empleadoNuevo 	= null;
			empleadoAnt 	= null;
			response 		= null;
			validar 		= null;
			errors 			= null;
			valido			= null;
		}

	}
}
