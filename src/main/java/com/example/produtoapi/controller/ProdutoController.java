package com.example.produtoapi.controller;

import com.example.produtoapi.model.Produto;
import com.example.produtoapi.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProdutoController {
    private final ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping("salvar")
    public String salvar(@RequestBody Produto produto){
        System.out.println("Produto recebido" + "\n" + produto.toString());

        var newId = UUID.randomUUID().toString();
        produto.setId(newId);

        produtoRepository.save(produto);
        return "Produto salvo com sucesso!" + "\n" + produto.toString();
    }

    @GetMapping("listar")
    public List<Produto> listar(){
        return produtoRepository.findAll();
    }

    @GetMapping ("listar/{id}")
    public Produto listaPorId(String id){
        /*
        Optional<Produto> produto= produtoRepository.findById(id);
        if(produto.isPresent()){
            return produto.get();
        }
        return null;

        return produto.isPresente() ? produto.get() : null;
        */
        return produtoRepository.findById(id).orElse(null);
    }

    /*@GetMapping("listar/{id}")
    public Produto listarPorId(@PathVariable String id){
        return produtoRepository.findById(id).get();
    }*/

    @PutMapping("editar/{id}")
    public Produto editar(@PathVariable String id,  @RequestBody Produto produto){
        Optional<Produto> produtoEncontrado = produtoRepository.findById(id);

        if(produtoEncontrado.isPresent()){
            System.out.println("Produto encontrado" + "\n" + produtoEncontrado.get().toString());

            Produto produtoEditado = produtoEncontrado.get();
            produtoEditado.setNome(produto.getNome());
            produtoEditado.setDescricao(produto.getDescricao());
            produtoEditado.setCategoria(produto.getCategoria());
            produtoEditado.setPreco(produto.getPreco());

            System.out.println("Produto editado" + "\n" + produtoEditado.toString());

            return produtoRepository.save(produtoEditado);
        }
        return null;
    }


   @DeleteMapping("delete/{id}")
    public String deletar(@PathVariable String id) {
       Optional <Produto> produtoEncontrado = produtoRepository.findById(id);

       if (produtoEncontrado.isPresent()) {
           produtoRepository.deleteById(produtoEncontrado.get().getId());
           return "Produto deletado com sucesso!";
       }
       return "Produto não encontrado!";
   }
}
