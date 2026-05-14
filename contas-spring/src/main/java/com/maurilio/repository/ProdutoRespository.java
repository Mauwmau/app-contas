package com.maurilio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maurilio.model.Produto;

public interface ProdutoRespository extends JpaRepository<Produto, Integer>{
  
}
