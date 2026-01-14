package com.solutions.todo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.solutions.todo.models.Cliente;

@Repository
public interface IClienteDao extends JpaRepository<Cliente,Integer>{
	
	@Query(value = "SELECT COUNT(*) FROM Cliente WHERE Telefono = ?1", nativeQuery = true)
	public int existeTelefono(String telefono);

	@Query(value = "SELECT COUNT(*) FROM Cliente WHERE Telefono = ?1", nativeQuery = true)
	public int existeEmail(String email);
}
