package com.testes.spring.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.testes.spring.model.Categoria;
import com.testes.spring.model.Produto;
import com.testes.spring.service.implement.ProdutoServiceImp;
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

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class TesteProdutoController {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProdutoServiceImp service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testeCriarProduto() throws Exception{

        Categoria categoria = new Categoria(null,"eletronico");
        Produto produto = new Produto(null, "Batedeira", 300.0, 4, categoria.getNome());

        Categoria categoriaNova = new Categoria(1L,"eletronico");
        Produto produtoNovo = new Produto(1L, "Batedeira", 300.0, 4, categoriaNova.getNome());

        when(service.salvar(produto)).thenReturn(produtoNovo);

        mockMvc.perform(
                        MockMvcRequestBuilders.post("/produtos")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(produto))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Batedeira"))
                .andExpect(jsonPath("$.preco").value(300.0))
                .andExpect(jsonPath("$.quantidade").value(4))
                .andExpect(jsonPath("$.categoria").value("eletronico"));

        verify(service).salvar(produto);
    }

    @Test
    void testeBuscarPorId() throws Exception {

        Long id = 1L;

        Categoria categoria = new Categoria(1L,"eletronico");
        Produto produto = new Produto(id, "Batedeira", 300.0, 4, categoria.getNome());

        when(service.buscarPorId(id)).thenReturn((produto));

        mockMvc.perform(
                        MockMvcRequestBuilders.get("/produtos/{id}", id)
                                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Batedeira"))
                .andExpect(jsonPath("$.preco").value(300.0))
                .andExpect(jsonPath("$.quantidade").value(4))
                .andExpect(jsonPath("$.categoria").value("eletronico"));

        verify(service).buscarPorId(id);
    }

    @Test
    void testarListarProdutos() throws Exception {

        Categoria categoria = new Categoria(1L,"eletronico");


        List<Produto> produtos = Arrays.asList(
                new Produto(1L, "Batedeira", 300.0, 4, categoria.getNome()),
                new Produto(2L, "Cafeteira", 500.0, 7, categoria.getNome())
        );

        when(service.listarTodos()).thenReturn(produtos);

        mockMvc.perform(MockMvcRequestBuilders.get("/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nome").value("Batedeira"))
                .andExpect(jsonPath("$[1].nome").value("Cafeteira"));

        verify(service).listarTodos();
    }

    @Test
    void testeDeletarProduto() throws Exception {

        Long id = 1L;

        mockMvc.perform(
                        MockMvcRequestBuilders.delete("/produtos/{id}", id)
                                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());

        verify(service).deletar(id);
    }

    @Test
    void testeAtualizarProduto() throws Exception{

        Long id = 1L;

        Categoria categoria = new Categoria(null,"eletronico");
        Produto produto = new Produto(null, "Batedeira", 300.0, 4, categoria.getNome());

        Categoria categoriaNova = new Categoria(id,"eletronico");
        Produto produtoNovo = new Produto(id, "Batedeira", 300.0, 4, categoriaNova.getNome());

        when(service.salvar(produto)).thenReturn(produtoNovo);

        mockMvc.perform(
                        MockMvcRequestBuilders.put("/produtos{id}", id)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(produto))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Batedeira"))
                .andExpect(jsonPath("$.preco").value(300.0))
                .andExpect(jsonPath("$.quantidade").value(4))
                .andExpect(jsonPath("$.categoria").value("eletronico"));

        verify(service).salvar(produto);
    }

    @Test
    void testeExceptionProduto() throws Exception{

        Long id = 1L;

        Categoria categoria = new Categoria(null,"eletronico");
        Produto produto = new Produto(null, "Batedeira", -300.0, 4, categoria.getNome());

        Categoria categoriaNova = new Categoria(id,"eletronico");
        Produto produtoNovo = new Produto(id, "Batedeira", -300.0, 4, categoriaNova.getNome());

        when(service.salvar(produto)).thenReturn(produtoNovo);

        mockMvc.perform(
                        MockMvcRequestBuilders.post("/produtos")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(produto))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Batedeira"))
                .andExpect(jsonPath("$.preco").value(-300.0))
                .andExpect(jsonPath("$.quantidade").value(4))
                .andExpect(jsonPath("$.categoria").value("eletronico"));

        assertThrows(Exception.class, () -> {
            service.salvar(produto);
        }, "O preço não pode ser menor ou igual a zero");

        verify(service).salvar(produto);
    }
}
