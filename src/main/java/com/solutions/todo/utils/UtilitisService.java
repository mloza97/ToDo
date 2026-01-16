package com.solutions.todo.utils;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UtilitisService {

	@Autowired
	private ModelMapper modelMapper;

	/**
	 * Método genérico para mapear un DTO a una Entity
	 */
	public <D, E> E mapToEntity(D dto, Class<E> entityClass) {
		return modelMapper.map(dto, entityClass);
	}

	/**
	 * Método genérico para mapear una Entity a un DTO
	 */
	public <E, D> D mapToDTO(E entity, Class<D> dtoClass) {
		return modelMapper.map(entity, dtoClass);
	}

	/**
	 * DTO -> Entity EXISTENTE (UPDATE)
	 */
	public <D, E> void updateEntity(D dto, E entity) {
		modelMapper.map(dto, entity);
	}

}
