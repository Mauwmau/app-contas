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

import com.maurilio.model.Produto;
import com.maurilio.repository.ProdutoRespository;

@RestController
@RequestMapping("produto")
public class ProdutoController {
  private final ProdutoRespository produtoRespository;

    ProdutoController(ProdutoRespository produtoRespository) {
        this.produtoRespository = produtoRespository;
    }

    @GetMapping
    public List<Produto> index() {
      return produtoRespository.findAll();
    }

    @GetMapping("/{id}")
    public Produto getOne(@PathVariable("id") Integer id) {
      return produtoRespository.findById(id).orElse(null);
    }

    @PostMapping
    public Produto create(@RequestBody Produto produto) {
      System.out.println(produto.getNome());
      System.out.println(produto.getPreco());
      System.out.println(produto.getCategoria());
      return produtoRespository.save(produto);
    }

    @PutMapping("/{id}")
    public Produto update(@RequestBody Produto produto, @PathVariable("id") Integer id ) {
      Produto produtoExistente = produtoRespository.findById(id).orElse(null);

      if (produtoExistente == null) return null;

      produtoExistente.setNome(produto.getNome());
      produtoExistente.setPreco(produto.getPreco());
      produtoExistente.setCategoria(produto.getCategoria());
      return produtoRespository.save(produtoExistente);
    }

    @DeleteMapping("/{id}")
    public Produto delete(@PathVariable("id") Integer id) { 
      Produto produto = produtoRespository.findById(id).orElse(null);
      if (produto != null) {
        produtoRespository.delete(produto);
      }
      return produto;
    }
}
