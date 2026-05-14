package com.maurilio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maurilio.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer>{
}
