package br.com.fiap.ecommerce.api.controller;

import br.com.fiap.ecommerce.api.categoria.DadosCadastroCategoria;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("categorias")
public class CategoriaController {

    @PostMapping
    public void cadastrarCategoria(@RequestBody DadosCadastroCategoria dados){
        System.out.println(dados.nome());
    }
}
