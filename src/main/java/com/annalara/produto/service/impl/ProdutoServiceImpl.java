package com.annalara.produto.service.impl;

import com.annalara.produto.model.Produto;
import com.annalara.produto.repository.ProdutoRepository;
import com.annalara.produto.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository repository;

    @Override
    public Produto salvar(Produto produto) {
        try {
            return repository.save(produto);
        } catch(Exception ex){
            throw new RuntimeException("Erro ao salvar produto: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Optional<Produto> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Produto atualizar(Long id, Produto produto) {
        return null;
    }

    @Override
    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
