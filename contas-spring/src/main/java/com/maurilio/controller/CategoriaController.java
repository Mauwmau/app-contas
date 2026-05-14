package com.maurilio.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maurilio.model.Categoria;
import com.maurilio.repository.CategoriaRepository;

import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("categoria")
public class CategoriaController {

  private final CategoriaRepository categoriaRepository;

    CategoriaController(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

  @GetMapping
  public List<Categoria> index() {
    return categoriaRepository.findAll();
  }

  @GetMapping("/{id}")
  public Categoria getOne(@PathVariable("id") Integer id) {
    return categoriaRepository.findById(id).orElse(null);
  }

  @PostMapping
  public Categoria create(@RequestBody Categoria categoria) {
    return categoriaRepository.save(categoria);
  }

  @PutMapping("/{id}")
  public Categoria update(@RequestBody Categoria categoria, @PathVariable("id") Integer id ) {
    Categoria categoriaExistente = categoriaRepository.findById(id).orElse(null);

    if (categoriaExistente == null) return null;

    categoriaExistente.setNome(categoria.getNome());
    categoriaExistente.setDesconto(categoria.getDesconto());
    return categoriaRepository.save(categoriaExistente);

  }

  @DeleteMapping("/{id}")
  public Categoria delete(@PathVariable("id") Integer id) {
    Categoria categoria = categoriaRepository.findById(id).orElse(null);
    if (categoria != null) {
      categoriaRepository.delete(categoria);
    }
    return categoria;
  }
}
