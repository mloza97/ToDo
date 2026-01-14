package com.solutions.todo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.solutions.todo.models.Catalogo;

@Repository
public interface ICatalogoDao extends JpaRepository<Catalogo,Integer>{

	@Query(value = "WITH RECURSIVE catalogo_tree AS (\n"
			+ "    	SELECT * \n"
			+ "    	FROM public.catalogos \n"
			+ "    	WHERE \n"
			+ "			(?1 IS NULL AND id_padre IS NULL) \n"
			+ "			OR \n"
			+ "			(?1 IS NOT NULL AND id_catalogo = ?1) \n"
			+ "    	UNION ALL \n"
			+ "    	SELECT c.* \n"
			+ "    	FROM public.catalogos c \n"
			+ "    	INNER JOIN catalogo_tree ct \n"
			+ "     	   ON c.id_padre = ct.id_catalogo\n"
			+ "		) \n"
			+ "SELECT * FROM catalogo_tree;", nativeQuery = true)
	public List<Catalogo> catalogoTree(Long idPadre);
	
	@Query(value = "SELECT COUNT(*) FROM Catalogo WHERE clave = ?1", nativeQuery = true)
	public int existeClave(String clave);
	
	
}
