package com.testes.spring.controller;

import com.testes.spring.model.Produto;
import com.testes.spring.service.implement.ProdutoServiceImp;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoServiceImp service;

    @GetMapping()
    public ResponseEntity<List<Produto>> listarTodos(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscar(@PathVariable(value = "id") Long id){
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.buscarPorId(id));
    }

    @PostMapping()
    public ResponseEntity<Produto> salvar(@RequestBody @Valid Produto produto){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.salvar(produto));
    }

    @PutMapping("{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable(value = "id") Long id,
                                             @RequestBody @Valid Produto produto){
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.atualizar(id, produto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable(value = "id") Long id){
        service.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
