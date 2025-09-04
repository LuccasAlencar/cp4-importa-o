package com.cp4.importacao.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cp4.importacao.model.Importacao;
import com.cp4.importacao.repository.ImportacaoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ImportacaoService {
    
    @Autowired
    private ImportacaoRepository importacaoRepository;
    
    // Listar todas as importações
    public List<Importacao> listarTodas() {
        return importacaoRepository.findAllByOrderByDataEntradaDesc();
    }
    
    // Buscar importação por ID
    public Optional<Importacao> buscarPorId(Long id) {
        return importacaoRepository.findById(id);
    }
    
    // Salvar nova importação
    public Importacao salvar(Importacao importacao) {
        return importacaoRepository.save(importacao);
    }
    
    // Atualizar importação existente
    public Importacao atualizar(Importacao importacao) {
        if (importacao.getId() != null && importacaoRepository.existsById(importacao.getId())) {
            return importacaoRepository.save(importacao);
        }
        throw new RuntimeException("Importação não encontrada para atualização");
    }
    
    // Deletar importação
    public boolean deletar(Long id) {
        if (importacaoRepository.existsById(id)) {
            importacaoRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Buscar por status
    public List<Importacao> buscarPorStatus(String status) {
        return importacaoRepository.findByStatus(status);
    }
    
    // Buscar por origem
    public List<Importacao> buscarPorOrigem(String origem) {
        return importacaoRepository.findByOrigem(origem);
    }
    
    // Buscar por descrição 
    public List<Importacao> buscarPorDescricao(String descricao) {
        return importacaoRepository.findByDescricaoContainingIgnoreCase(descricao);
    }
    
    // Atualizar status de uma importação
    public Importacao atualizarStatus(Long id, String novoStatus) {
        Optional<Importacao> importacaoOpt = buscarPorId(id);
        if (importacaoOpt.isPresent()) {
            Importacao importacao = importacaoOpt.get();
            importacao.setStatus(novoStatus);
            return salvar(importacao);
        }
        throw new RuntimeException("Importação não encontrada");
    }
    
    // Contar total de importações
    public long contarTotal() {
        return importacaoRepository.count();
    }
    
    // Contar importações por status
    public long contarPorStatus(String status) {
        return importacaoRepository.findByStatus(status).size();
    }
}