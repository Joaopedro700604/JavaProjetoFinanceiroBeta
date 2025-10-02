package com.example.sistema.financeiro.Controller;

import com.example.sistema.financeiro.modelo.Pessoa;
import com.example.sistema.financeiro.TipoDeServico.PessoaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {
    private final PessoaService service;

    // injeta dependência de serviço
    public PessoaController(PessoaService service) {
        this.service = service;
    }

    // read
    @GetMapping
    public List<Pessoa> listar() {
        return service.listarTodos();
    }

    // create
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pessoa criar(@RequestBody Pessoa pessoa) {
        return service.salvar(pessoa);
    }

    // update (status)
    @PutMapping("/{id}/ativo")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizarStatus(@PathVariable Long id, @RequestBody Boolean ativo) {
        service.atualizarPropriedadeAtivo(id, ativo);
    }

    // delete
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluirPessoa(@PathVariable Long id) {
        service.excluir(id);
    }
}