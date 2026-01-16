package com.solutions.todo.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.solutions.todo.dao.IClienteDao;
import com.solutions.todo.models.Cliente;
import com.solutions.todo.service.IClienteService;

@Service("clientesService")
public class ClienteServiceImpl implements IClienteService{

	private static final Logger LOGGER = Logger.getLogger(ClienteServiceImpl.class);

	@Autowired
	IClienteDao clientesDao;

	/**
	 * Metodo para obtener una lista de clientes
	 */
	@Override
	public List<Cliente> obtenerClientes() throws Exception {
		try {
			return clientesDao.findAll();
		} catch (Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + ClienteServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "obtenerClientes" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );
			throw e;
		}
	}

	/**
	 * Metodo para obtener cliente por id
	 */
	@Override
	public Cliente obtenerClienteID(Integer id) throws Exception {
		try {
			return clientesDao.findById(id).orElse(null);
		}catch(Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + ClienteServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "obtenerClienteID" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );
			throw e;
		}
	}

	/**
	 * Bloque de validacion de parametros de entrada para el cliente.
	 */
	@Override
	@Transactional(readOnly = true)
	public String validar(Cliente cliente) {
		// Es necesario la direccion de facturacion
		if(cliente.getDireccionFacturacion() == null || cliente.getDireccionFacturacion().equals(null)) {
			return "El cliente debe de tener una direccion de facturacion.";
		}
		
		// Validar que no se repita el numero de telefono en mas de un cliente
		if(cliente.getTelefono() != null) {
			if(clientesDao.existeTelefono(cliente.getTelefono().toString()) > 0 ) {
				return "Ya existe un cliente con el mismo numero de telefono.";
			}
		}
		
		// Validar que no se repita el email en mas de un cliente
		if(cliente.getEmail() != null) {
			if(clientesDao.existeEmail(cliente.getEmail().toString()) > 0 ) {
				return "Ya existe un cliente con el mismo email.";
			}
		}
		
		return "Exito";
	}

	/**
	 * Metodo que permite guardar un cliente
	 */
	@Override
	public Cliente guardarCliente(Cliente cliente) throws Exception {
		LocalDateTime ahora = null;
		try {
			ahora = LocalDateTime.now();

			cliente.setFechaRegistro(ahora);
			cliente.setUsuarioCreacion((cliente.getUsuarioCreacion() == null || cliente.getUsuarioCreacion().equals(null)) ? "System" : cliente.getUsuarioCreacion());
			cliente.setFechaCreacion(ahora);

			return clientesDao.save(cliente);
		}catch(Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + ClienteServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "guardarCliente" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );

			throw e;
		} finally {
			ahora = null;
		}
	}

	/**
	 * Metodo que permite modificar un cliente
	 */
	@Override
	public Cliente modificarCliente(Cliente cliente) throws Exception {
		LocalDateTime ahora = null;
		try {
			ahora = LocalDateTime.now();

			cliente.setFechaModificacion(ahora);
			cliente.setUsuarioModificacion((cliente.getUsuarioModificacion() == null || cliente.getUsuarioModificacion().equals(null)) ? "System" : cliente.getUsuarioModificacion());

			return clientesDao.save(cliente);
		}catch(Exception e) {
			LOGGER.error( "ERROR UBICACIÓN    :" + ClienteServiceImpl.class.getCanonicalName());
			LOGGER.error( "ERROR METODO       :" + "modificarCliente" );
			LOGGER.error( "ERROR MENSAJE      :" + e.getMessage() );
			LOGGER.error( "ERROR DESCRIPCION  :" , e );

			throw e;
		} finally {
			ahora = null;
		}
	}

}
