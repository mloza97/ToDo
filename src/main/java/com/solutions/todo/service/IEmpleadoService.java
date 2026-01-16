package com.solutions.todo.service;

import java.util.List;

import com.solutions.todo.models.Empleado;

public interface IEmpleadoService {
	List<Empleado> obtenerEmpleados() throws Exception;
	Empleado obtenerEmpleadoID(Integer id) throws Exception;
	String validar(Empleado empleado);
	Empleado guardarEmpleado(Empleado empleado) throws Exception;
	Empleado modificarEmpleado(Empleado empleado) throws Exception;
}
