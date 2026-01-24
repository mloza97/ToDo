package com.solutions.todo.service;

import java.util.List;

import com.solutions.todo.models.Cliente;

public interface IClienteService {
	List<Cliente> obtenerClientes() throws Exception;
	Cliente obtenerClienteID(Integer id) throws Exception;
	String validar(Cliente clienteNuv, Cliente clienteAnt, Integer op);
	Cliente guardarCliente(Cliente cliente) throws Exception;
	Cliente modificarCliente(Cliente cliente) throws Exception;
}
