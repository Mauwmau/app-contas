package com.maurilio.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maurilio.model.Funcionario;
import com.maurilio.repository.FuncionarioRespository;

@RestController
@RequestMapping("/funcionario")
public class FuncionarioController {

  private final FuncionarioRespository funcionarioRespository;

  FuncionarioController(FuncionarioRespository funcionarioRespository) {
      this.funcionarioRespository = funcionarioRespository;
  }

  @GetMapping
  public List<Funcionario> index() {
    return funcionarioRespository.findAll();
  }

  @GetMapping("/{id}")
  public Funcionario getOne(@PathVariable("id") Integer id) {
    return funcionarioRespository.findById(id).orElse(null);
  }

  @PostMapping
  public Funcionario create(@RequestBody Funcionario funcionario) {
    return funcionarioRespository.save(funcionario);
  }

  @PutMapping("/{id}")
  public Funcionario update(@RequestBody Funcionario funcionario, @PathVariable("id") Integer id ) {
    Funcionario funcionarioExistente = funcionarioRespository.findById(id).orElse(null);

    if (funcionarioExistente == null) return null;

    funcionarioExistente.setNome(funcionario.getNome());
    funcionarioExistente.setTelefone(funcionario.getTelefone());
    return funcionarioRespository.save(funcionarioExistente);
  }

  @DeleteMapping("/{id}")
  public Funcionario delete(@PathVariable("id") Integer id) { 
    Funcionario funcionario = funcionarioRespository.findById(id).orElse(null);
    if (funcionario != null) {
      funcionarioRespository.delete(funcionario);
    }
    return funcionario;
  }

}
