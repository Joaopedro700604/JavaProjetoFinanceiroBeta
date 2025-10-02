package com.example.sistema.financeiro.TipoDeServico;


import com.example.sistema.financeiro.modelo.Categoria;
import com.example.sistema.financeiro.Repositorio.CategoriaRepositorio;
import com.example.sistema.financeiro.modelo.Lancamento;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepositorio repository;

    // injeta repositório
    public CategoriaService(CategoriaRepositorio repository) {
        this.repository = repository;
    }

    // salva uma categoria no banco e valida
    @Transactional
    public Categoria salvar(Categoria categoria) {
        if (categoria.getNome() == null || categoria.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da categoria é obrigatório");
        }

        repository.findByNome(categoria.getNome())
                .ifPresent(c -> {
                    throw new RuntimeException("Já existe uma categoria com este nome");
                });

        return repository.save(categoria);
    }

    // busca por nome
    public List<Categoria> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    // lista só as ativas
    public List<Categoria> listarTodasAtivas() {
        return repository.findByAtivoTrue();
    }

    // atualiza o nome
    @Transactional
    public Categoria mudarNome(Long id, String novoNome) {
        Categoria categoria = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrado"));
        categoria.setNome(novoNome);
        return repository.save(categoria);
    }

    // desativa uma categoria
    @Transactional
    public void desativar(Long id) {
        Categoria categoria = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));
        categoria.setAtivo(false);
        repository.save(categoria);
    }
}