package com.maurilio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maurilio.model.Funcionario;

public interface FuncionarioRespository extends JpaRepository<Funcionario, Integer> {

}
