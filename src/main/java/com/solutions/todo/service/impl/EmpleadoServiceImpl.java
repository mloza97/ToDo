package com.solutions.todo.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.solutions.todo.dao.IEmpleadoDao;
import com.solutions.todo.dto.EmpleadoDTO;
import com.solutions.todo.models.Empleado;
import com.solutions.todo.service.IEmpleadoService;

@Service("empleadoService")
public class EmpleadoServiceImpl implements IEmpleadoService{
	
	private static final Logger LOGGER = Logger.getLogger(EmpleadoServiceImpl.class);

	@Autowired
	IEmpleadoDao empleadoDao;

	/**
	 * Metodo para obtener una lista de empleados
	 */
	@Override
	public List<Empleado> obtenerEmpleados() throws Exception {
		try {
			return empleadoDao.findAll();
		} catch (Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + EmpleadoServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "obtenerEmpleados" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );
			throw e;
		}
	}

	/**
	 * Metodo para obtener empleado por id
	 */
	@Override
	public Empleado obtenerEmpleadoID(Integer id) throws Exception {
		try {
			return empleadoDao.findById(id).orElse(null);
		}catch(Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + EmpleadoServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "obtenerEmpleadoID" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );
			throw e;
		}
	}

	/**
	 * Bloque de validacion de parametros de entrada para el empleado.
	 */
	@Override
	@Transactional(readOnly = true)
	public String validar(Empleado empleadoMod, Empleado empleadoAnt, Integer op) {
		// Si es op = 1 es insert
		if(op == 1) {
			// Validar que no se repita el numero de telefono en mas de un empleado
			if(empleadoMod.getTelefono() != null) {
				if(empleadoDao.existeTelefono(empleadoMod.getTelefono().toString()) > 0 ) {
					return "Ya existe un empleado con el mismo numero de telefono.";
				}
			}
			
			// Validar que no se repita el email en mas de un empleado
			if(empleadoMod.getEmail() != null) {
				if(empleadoDao.existeEmail(empleadoMod.getEmail().toString()) > 0 ) {
					return "Ya existe un empleado con el mismo email.";
				}
			}
		} else {
			// Validar que no se repita el numero de telefono en mas de un empleado
			if(empleadoMod.getTelefono() != null && !Objects.equals(empleadoMod.getTelefono(), empleadoAnt.getTelefono())) {
				if(empleadoDao.existeTelefono(empleadoMod.getTelefono().toString()) > 0 ) {
					return "Ya existe un empleado con el mismo numero de telefono.";
				}
			}
			
			// Validar que no se repita el email en mas de un empleado
			if(empleadoMod.getEmail() != null && !Objects.equals(empleadoMod.getEmail(), empleadoAnt.getEmail())) {
				if(empleadoDao.existeEmail(empleadoMod.getEmail().toString()) > 0 ) {
					return "Ya existe un empleado con el mismo email.";
				}
			}
		}
		
		
		return "Exito";
	}

	/**
	 * Metodo que permite guardar un empleado
	 */
	@Override
	public Empleado guardarEmpleado(Empleado empleado) throws Exception {
		LocalDateTime ahora = null;
		try {
			ahora = LocalDateTime.now();
			
			empleado.setUsuarioCreacion((empleado.getUsuarioCreacion() == null || empleado.getUsuarioCreacion().equals(null)) ? "System" : empleado.getUsuarioCreacion());
			empleado.setFechaCreacion(ahora);

			return empleadoDao.save(empleado);
		}catch(Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + EmpleadoServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "guardarEmpleado" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );

			throw e;
		} finally {
			ahora = null;
		}
	}

	/**
	 * Metodo que permite modificar un empleado
	 */
	@Override
	public Empleado modificarEmpleado(Empleado empleado) throws Exception {
		LocalDateTime ahora = null;
		try {
			ahora = LocalDateTime.now();

			empleado.setFechaModificacion(ahora);
			empleado.setUsuarioModificacion((empleado.getUsuarioModificacion() == null || empleado.getUsuarioModificacion().equals(null)) ? "System" : empleado.getUsuarioModificacion());

			return empleadoDao.save(empleado);
		}catch(Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + EmpleadoServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "modificarEmpleado" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );

			throw e;
		} finally {
			ahora = null;
		}
	}

}
