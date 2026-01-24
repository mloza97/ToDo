package com.solutions.todo.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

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
	public String validar(Cliente clienteNuv, Cliente clienteAnt, Integer op) {
		
		// Si es op = 1 es insert
				if(op == 1) {
					// Validar que no se repita el numero de telefono en mas de un cliente
					if(clienteNuv.getTelefono() != null) {
						if(clientesDao.existeTelefono(clienteNuv.getTelefono().toString()) > 0 ) {
							return "Ya existe un cliente con el mismo numero de telefono.";
						}
					}
					
					// Validar que no se repita el email en mas de un cliente
					if(clienteNuv.getEmail() != null) {
						if(clientesDao.existeEmail(clienteNuv.getEmail().toString()) > 0 ) {
							return "Ya existe un cliente con el mismo email.";
						}
					}
				} else {
					// Validar que no se repita el numero de telefono en mas de un cliente
					if(clienteNuv.getTelefono() != null && !Objects.equals(clienteNuv.getTelefono(), clienteAnt.getTelefono())) {
						if(clientesDao.existeTelefono(clienteNuv.getTelefono().toString()) > 0 ) {
							return "Ya existe un cliente con el mismo numero de telefono.";
						}
					}
					
					// Validar que no se repita el email en mas de un cliente
					if(clienteNuv.getEmail() != null && !Objects.equals(clienteNuv.getEmail(), clienteAnt.getEmail())) {
						if(clientesDao.existeEmail(clienteNuv.getEmail().toString()) > 0 ) {
							return "Ya existe un cliente con el mismo email.";
						}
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
