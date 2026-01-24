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
			+ "			(id_padre IS NULL) \n"
			+ "    	UNION ALL \n"
			+ "    	SELECT c.* \n"
			+ "    	FROM public.catalogos c \n"
			+ "    	INNER JOIN catalogo_tree ct \n"
			+ "     	   ON c.id_padre = ct.id_catalogo\n"
			+ "		) \n"
			+ "SELECT * FROM catalogo_tree;", nativeQuery = true)
	public List<Catalogo> catalogoTree();
	
	@Query(value = "WITH RECURSIVE catalogo_tree AS (\n"
			+ "    	SELECT * \n"
			+ "    	FROM public.catalogos \n"
			+ "    	WHERE \n"
			+ "			(:idPadre IS NULL AND id_padre IS NULL)\n"
			+ "     OR\n"
			+ "         (:idPadre IS NOT NULL AND id_catalogo = :idPadre)\n"
			+ "    	UNION ALL \n"
			+ "    	SELECT c.* \n"
			+ "    	FROM public.catalogos c \n"
			+ "    	INNER JOIN catalogo_tree ct \n"
			+ "     	   ON c.id_padre = ct.id_catalogo\n"
			+ "		) \n"
			+ "SELECT * FROM catalogo_tree WHERE id_padre = ?1;", nativeQuery = true)
	public List<Catalogo> catalogoTreePadre(Long idPadre);
	
	@Query(value = "SELECT COUNT(*) FROM Catalogos WHERE clave = ?1", nativeQuery = true)
	public int existeClave(String clave);
	
	@Query(value = "SELECT id_catalogo, nombre, descripcion, clave, tipo, id_padre, es_padre, usuario_creacion, fecha_creacion, usuario_modificacion, fecha_modificacion \n"
			+ "FROM public.catalogos \n"
			+ "WHERE es_padre = ?1\n"
			+ "AND id_catalogo = ?2", nativeQuery = true)
	public Catalogo catalogoPadreONo(Boolean esPadre, Long idCatalogo);
	
	@Query(value = "SELECT id_catalogo, nombre, descripcion, clave, tipo, id_padre, es_padre, usuario_creacion, fecha_creacion, usuario_modificacion, fecha_modificacion \n"
			+ "FROM public.catalogos \n"
			+ "WHERE es_padre = ?1\n", nativeQuery = true)
	public List<Catalogo> lCatalogoGerarquia(Boolean esPadre);
	
	
}
