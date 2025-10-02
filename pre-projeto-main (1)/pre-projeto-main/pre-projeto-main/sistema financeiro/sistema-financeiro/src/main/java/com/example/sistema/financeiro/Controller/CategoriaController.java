package com.example.sistema.financeiro.Controller;


import com.example.sistema.financeiro.modelo.Categoria;
import com.example.sistema.financeiro.TipoDeServico.CategoriaService;
import com.example.sistema.financeiro.modelo.Lancamento;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService service;

    // injeta dependência de serviço
    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    //create
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Categoria criar(@RequestBody Categoria categoria) {
        return service.salvar(categoria);
    }

    //read (se o nome nn for fornecido, lista todas)
    @GetMapping
    public List<Categoria> listar(@RequestParam(required = false) String nome) {
        if (nome != null) {
            return service.buscarPorNome(nome);
        }
        return service.listarTodasAtivas();
    }

    // update
    @PutMapping("/{id}/nome")
    public Categoria mudarNome(@PathVariable Long id, @RequestBody String novoNome) {
        return service.mudarNome(id, novoNome);
    }

    //delete
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void desativar(@PathVariable Long id) {
        service.desativar(id);
    }
}