package com.cp4.importacao.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.cp4.importacao.model.Importacao;

import java.util.List;

@Repository
public interface ImportacaoRepository extends JpaRepository<Importacao, Long> {
    
    // Buscar por status
    List<Importacao> findByStatus(String status);
    
    // Buscar importações por origem
    List<Importacao> findByOrigem(String origem);
    
    // Buscar por texto na descrição
    List<Importacao> findByDescricaoContainingIgnoreCase(String descricao);
    
    // Buscar por múltiplos critérios
    @Query("SELECT i FROM Importacao i WHERE " +
           "(:status IS NULL OR i.status = :status) AND " +
           "(:origem IS NULL OR i.origem = :origem)")
    List<Importacao> findByStatusAndOrigem(@Param("status") String status, 
                                          @Param("origem") String origem);
    
    // Ordenar por data de entrada
    List<Importacao> findAllByOrderByDataEntradaDesc();
}