package com.annalara.produto.service;

import com.annalara.produto.model.Categoria;
import com.annalara.produto.model.Produto;
import com.annalara.produto.repository.ProdutoRepository;
import com.annalara.produto.service.impl.ProdutoServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProdutoServiceImplTest {

    @Mock
    private ProdutoRepository repository;
    @InjectMocks
    private ProdutoServiceImpl service;

    @Test
    void testaSalvarProduto(){
        Categoria categoria = new Categoria(1L,"Limpeza");
        Produto produto = new Produto(1L,"Esponja",2.15,12,categoria);

        when(repository.save(produto)).thenReturn(
                new Produto(1L,"Esponja",2.15,12,categoria));

        Produto resultado = service.salvar(produto);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Esponja", resultado.getNome());
        assertEquals(2.15,resultado.getPreco());
        assertEquals(12,resultado.getQuantidade());
        assertEquals(categoria, resultado.getCategoria());

        verify(repository).save(produto);
    }

    @Test
    void testaCategoriaInexistente(){
        Categoria categoria = new Categoria(1L,"Limpeza");
        Categoria categoriaFalsa = new Categoria(2L,"Lanches");
        Produto produto = new Produto(1L,"Esponja",2.15,12,categoriaFalsa);

        when(repository.save(produto)).thenThrow(new RuntimeException("Essa Categoria não existe"));
        RuntimeException excecao = assertThrows(RuntimeException.class, () -> {
            service.salvar(produto);
        });
        assertEquals("Erro ao salvar produto: Essa Categoria não existe", excecao.getMessage());

        verify(repository).save(produto);
    }


    @Test
    void testaListarTodos(){
        Categoria categoria = new Categoria(1L,"Limpeza");
        List<Produto> produtos = Arrays.asList(
                new Produto(1L,"Esponja",2.15,12,categoria),
                new Produto(2L,"Detergente",6.00,12,categoria),
                new Produto(3L,"Amaciante",23.90,12,categoria));

        when(repository.findAll()).thenReturn(produtos);

        List<Produto> resultado = service.listarTodos();

        assertEquals(3, resultado.size());
        assertEquals("Esponja", resultado.get(0).getNome());
        assertEquals("Detergente", resultado.get(1).getNome());
        assertEquals("Amaciante", resultado.get(2).getNome());

        verify(repository).findAll();
    }

    @Test
    void testaDeletar(){
        Long id = 1L;
        service.deletar(id);
        verify(repository).deleteById(id);
    }
}
