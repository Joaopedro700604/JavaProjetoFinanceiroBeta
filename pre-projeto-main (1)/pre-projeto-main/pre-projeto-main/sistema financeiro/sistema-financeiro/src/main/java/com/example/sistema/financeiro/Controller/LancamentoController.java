package com.example.sistema.financeiro.Controller;

import com.example.sistema.financeiro.modelo.Lancamento;
import com.example.sistema.financeiro.TipoDeServico.LancamentoService;
import com.example.sistema.financeiro.modelo.TipoLancamento;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/lancamentos")
public class LancamentoController {
    private final LancamentoService service;

    // injeta dependência de serviço
    public LancamentoController(LancamentoService service) {
        this.service = service;
    }

    // read
    @GetMapping
    public List<Lancamento> pesquisar(
            @RequestParam(required = false) String descricao,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataVencimentoDe,
            @RequestParam(required = false) TipoLancamento tipo) {

        return service.pesquisar(descricao, dataVencimentoDe, tipo);
    }

    // ler saldo
    @GetMapping("/{pessoaId}/saldo")
    public BigDecimal calcularSaldo(@PathVariable Long pessoaId) {
        return service.calcularSaldoPorPessoa(pessoaId);
    }

    // create
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Lancamento criar(@RequestBody Lancamento lancamento) {
        return service.salvar(lancamento);
    }

    // update (valor)
    @PutMapping("/{id}/valor")
    public Lancamento mudarValor(@PathVariable Long id, @RequestBody BigDecimal novoValor) {
        return service.mudarValor(id, novoValor);
    }

    // delete
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // Retorna 204 No Content
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}