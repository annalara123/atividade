package com.annalara.produto.service;

import com.annalara.produto.model.Produto;

import java.util.List;
import java.util.Optional;

public interface ProdutoService {

    Produto salvar(Produto produto);

    Optional<Produto> buscarPorId(Long id);

    List<Produto> listarTodos();

    Produto atualizar(Long id, Produto produto);

    void deletar(Long id);
}
