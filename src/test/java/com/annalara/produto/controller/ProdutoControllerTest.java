package com.annalara.produto.controller;

import com.annalara.produto.model.Categoria;
import com.annalara.produto.model.Produto;
import com.annalara.produto.service.ProdutoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class ProdutoControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private ProdutoService service;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testaCriarProduto() throws Exception{
        Categoria categoria = new Categoria(1L,"Limpeza");
        Produto produto = new Produto(null,"Esponja",2.15,12,categoria);
        Produto produtoSalvo = new Produto(1L,"Esponja",2.15,12,categoria);

        when(service.salvar(any(Produto.class))).thenReturn(produtoSalvo);

        mockMvc.perform(
                        MockMvcRequestBuilders.post("/produtos")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(produto))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Esponja"))
                .andExpect(jsonPath("$.categoria").value(categoria));
        verify(service).salvar(any(Produto.class));
    }

    @Test
    void testaProdutoEncontradoPorId() throws Exception{
        Categoria categoria = new Categoria(1L,"Limpeza");
        Produto produto = new Produto(1L,"Esponja",2.15,12,categoria);

        when(service.buscarPorId(1L)).thenReturn(Optional.of(produto));

        mockMvc.perform(MockMvcRequestBuilders.get("/produtos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Esponja"))
                .andExpect(jsonPath("$.preco").value(2.15))
                .andExpect(jsonPath("$.quantidade").value(12))
                .andExpect(jsonPath("$.categoria").value(categoria));
        verify(service).buscarPorId(1L);

    }

    @Test
    void testaListaProdutos() throws Exception {
        Categoria categoria = new Categoria(1L,"Limpeza");
        List<Produto> produtos = Arrays.asList(
                new Produto(1L,"Esponja",2.15,12,categoria),
                new Produto(2L,"Detergente",6.00,12,categoria),
                new Produto(3L,"Amaciante",23.90,12,categoria));

        when(service.listarTodos()).thenReturn(produtos);

        mockMvc.perform(MockMvcRequestBuilders.get("/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].nome").value("Esponja"))
                .andExpect(jsonPath("$[1].nome").value("Detergente"))
                .andExpect(jsonPath("$[2].nome").value("Amaciante"));

        verify(service).listarTodos();
    }

    @Test
    void testaDeletarProduto() throws Exception {
        Categoria categoria = new Categoria(1L,"Limpeza");
        Produto produto = new Produto(1L,"Esponja",2.15,12,categoria);

        when(service.buscarPorId(1L)).thenReturn(Optional.of(produto));

        mockMvc.perform(MockMvcRequestBuilders.delete("/produtos/1"))
                .andExpect(status().isNoContent());

        verify(service).deletar(1L);
    }

}
