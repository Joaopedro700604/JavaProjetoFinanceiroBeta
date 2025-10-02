package com.example.sistema.financeiro.Repositorio;

import com.example.sistema.financeiro.modelo.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoriaRepositorio extends JpaRepository<Categoria, Long> {
    // busca exata por nome
    Optional<Categoria> findByNome(String nome);

    // busca por nome
    List<Categoria> findByNomeContainingIgnoreCase(String nome);


    // consulta por categorias ativas
    List<Categoria> findByAtivoTrue();
}