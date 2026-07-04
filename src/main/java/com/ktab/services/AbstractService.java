package com.ktab.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ktab.model.AbstractModel;

public abstract class AbstractService<E extends AbstractModel,R extends JpaRepository<E,Long>> {
	@Autowired protected R repo;
	public E getByID(Long id) {
		return repo.findById(id).orElseGet(null);
	}
	public List<E> getAll() {
		return repo.findAll();
	}
	public E insert(E entity) {
		return repo.save(entity);
	}
	public E update(E entity) {
		if(entity.getId()==null)
			return null;
		return repo.save(entity);
	}
	public void delete(E entity) {
		repo.delete(entity);
	}
}
