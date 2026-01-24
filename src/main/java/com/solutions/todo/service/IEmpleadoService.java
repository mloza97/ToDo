package com.solutions.todo.service;

import java.util.List;

import com.solutions.todo.models.Empleado;

public interface IEmpleadoService {
	List<Empleado> obtenerEmpleados() throws Exception;
	Empleado obtenerEmpleadoID(Integer id) throws Exception;
	String validar(Empleado empleadoMod, Empleado empleadoAnt, Integer op);
	Empleado guardarEmpleado(Empleado empleado) throws Exception;
	Empleado modificarEmpleado(Empleado empleado) throws Exception;
}
