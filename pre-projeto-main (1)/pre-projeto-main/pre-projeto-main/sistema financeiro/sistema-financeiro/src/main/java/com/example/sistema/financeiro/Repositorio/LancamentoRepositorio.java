package com.example.sistema.financeiro.Repositorio;

import com.example.sistema.financeiro.modelo.Lancamento;
import com.example.sistema.financeiro.modelo.TipoLancamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface LancamentoRepositorio extends JpaRepository<Lancamento, Long> {

    // busca por descrição + datavencimento + tipo
    List<Lancamento> findByDescricaoContainingAndDataVencimentoGreaterThanEqualAndTipo(
            String descricao, LocalDate dataVencimento, TipoLancamento tipo);

    // busca por descrição + datavencimento
    List<Lancamento> findByDescricaoContainingAndDataVencimentoGreaterThanEqual(
            String descricao, LocalDate dataVencimento);

    // busca exata por descrição
    List<Lancamento> findByDescricaoContaining(String descricao);

    // busca por data de vencimento futuras ou de agora
    List<Lancamento> findByDataVencimentoGreaterThanEqual(LocalDate data);

    // busca por tipo
    List<Lancamento> findByTipo(TipoLancamento tipo);

    // busca por lançamentos de alguma pessoa em específico
    List<Lancamento> findByPessoaId(Long pessoaId);

    // busca por descrição
    List<Lancamento> findByDescricaoIgnoreCaseContaining(String descricao);
}