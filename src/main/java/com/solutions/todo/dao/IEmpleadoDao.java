package com.solutions.todo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.solutions.todo.models.Empleado;

@Repository
public interface IEmpleadoDao extends JpaRepository<Empleado, Integer>{
	
	@Query(value = "SELECT COUNT(*) FROM Empleados WHERE Telefono = ?1", nativeQuery = true)
	public int existeTelefono(String telefono);

	@Query(value = "SELECT COUNT(*) FROM Empleados WHERE mail = ?1", nativeQuery = true)
	public int existeEmail(String email);

}
