package com.testes.spring.service;

import com.testes.spring.model.Categoria;
import com.testes.spring.model.Produto;
import com.testes.spring.repository.CategoriaRepository;
import com.testes.spring.repository.ProdutoRepository;
import com.testes.spring.service.implement.ProdutoServiceImp;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TesteProdutoService {

    @Mock
    private ProdutoRepository produtoRepository;

    @Mock
    private CategoriaRepository categoriaRepository;


    @InjectMocks
    private ProdutoServiceImp service;

    @Test
    void testeSalvarProduto(){


        Produto produto = new Produto(null, "Batedeira", 300.0, 4, "eletronico");


        when(produtoRepository.save(produto)).thenReturn(new Produto(1L, "Batedeira", 300.0, 4, "eletronico"));

        Produto resultado = service.salvar(produto);

        assertNotNull(resultado, "O resultado não deve ser nulo.");

        assertEquals(1L, resultado.getId(), "O ID retornado deve ser 1L.");

        assertEquals("Batedeira", resultado.getNome(), "O nome retornado deve ser Batedeira.");

        assertEquals(300.0, resultado.getPreco(), "O preço retornado deve ser 300.");

        assertEquals(4, resultado.getQuantidade(), "A quantidade retornado deve ser 4.");

        assertEquals("eletronico", resultado.getCategoria(), "A categoria retornado deve ser eletronico.");

        verify(produtoRepository).save(produto);
    }

    @Test
    void testePrecoInvalido(){

        Produto produto = new Produto(null, "Batedeira", 300.0, 4, "eletronico");
        Categoria categoria = new Categoria(null,"eletronico");

        when(categoriaRepository.save(categoria)).thenReturn(new Categoria(1L, "eletronico"));
        when(produtoRepository.save(produto)).thenReturn(new Produto(1L, "Batedeira", -300.0, 4, categoria.getNome()));

        assertThrows(Exception.class, () -> {
            service.salvar(produto);
        }, "O preço não pode ser menor ou igual a zero");

        verify(produtoRepository).save(produto);
    }

    @Test
    void testeCategoriaInvalida(){

        Produto produto = new Produto(null, "Batedeira", 300.0, 4, "eletronico");
        Categoria categoria = new Categoria(null,"eletronico");

        when(categoriaRepository.save(categoria)).thenReturn(new Categoria(1L, "eletronico"));
        when(produtoRepository.save(produto)).thenReturn(new Produto(1L, "Batedeira", 300.0, 4, "Mobilia"));

        assertThrows(Exception.class, () -> {
            service.salvar(produto);
        }, "A categoria deve ser valida");

        verify(produtoRepository).save(produto);
    }

    @Test
    void testeAtualizarProduto(){

        Long id = 1L;

        Produto produto = new Produto(null, "Batedeira", 300.0, 4, "eletronico");
        Categoria categoria = new Categoria(null,"eletronico");

        when(categoriaRepository.save(categoria)).thenReturn(new Categoria(1L, "eletronico"));
        when(produtoRepository.save(produto)).thenReturn(new Produto(1L, "Batedeira", 300.0, 4, categoria.getNome()));

        Produto resultado = service.atualizar(id, produto);

        assertNotNull(resultado, "O resultado não deve ser nulo.");

        assertEquals(id, resultado.getId(), "O ID retornado deve ser 1L.");

        assertEquals("Batedeira", resultado.getNome(), "O nome retornado deve ser Batedeira.");

        assertEquals(300.0, resultado.getPreco(), "O preço retornado deve ser 300.");

        assertEquals(4, resultado.getQuantidade(), "A quantidade retornado deve ser 4.");

        assertEquals("eletronico", resultado.getCategoria(), "A categoria retornado deve ser eletronico.");

        verify(produtoRepository).save(produto);
    }

    @Test
    void testeDeletarProduto(){

        Long id = 1L;

        service.deletar(id);

        verify(produtoRepository).deleteById(id);
    }
}
