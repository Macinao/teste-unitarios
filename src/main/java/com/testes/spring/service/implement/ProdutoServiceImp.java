package com.testes.spring.service.implement;

import com.testes.spring.model.Produto;
import com.testes.spring.repository.CategoriaRepository;
import com.testes.spring.repository.ProdutoRepository;
import com.testes.spring.service.ProdutoService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoServiceImp implements ProdutoService {

    private final ProdutoRepository produtoRepository;

    private final CategoriaRepository categoriaRepository;

    @Override
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    @Override
    public Produto buscarPorId(Long id) {

        return produtoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado com o ID: " + id));
    }

    @Override
    public Produto salvar(Produto produto) {

        if(produto.getPreco() < 0){
            throw new IllegalArgumentException("O preço do produto não pode ser negativo.");
        }

        validaCategoria(produto.getCategoria());

        return produtoRepository.save(produto);
    }

    @Override
    public Produto atualizar(Long id, Produto produto) {

        Produto novoProduto = buscarPorId(id);

        novoProduto.setId(produto.getId());
        novoProduto.setNome(produto.getNome());
        novoProduto.setCategoria(produto.getCategoria());
        novoProduto.setPreco(produto.getPreco());
        novoProduto.setQuantidade(produto.getQuantidade());

        return produtoRepository.save(novoProduto);
    }

    @Override
    public void deletar(Long id) {

        buscarPorId(id);

        produtoRepository.deleteById(id);
    }

    public void validaCategoria(String categoria){
        categoriaRepository.findCategoriaByNome(categoria)
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrado!"));
    }
}
