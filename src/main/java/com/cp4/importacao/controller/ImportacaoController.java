package com.cp4.importacao.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cp4.importacao.model.Importacao;
import com.cp4.importacao.service.ImportacaoService;

import java.util.List;
import java.util.Optional;

@Controller
public class ImportacaoController {
    
    @Autowired
    private ImportacaoService importacaoService;
    
    // Página principal - listar todas as importações
    @GetMapping("/")
    public String listarImportacoes(Model model) {
        List<Importacao> importacoes = importacaoService.listarTodas();
        model.addAttribute("importacoes", importacoes);
        model.addAttribute("novaImportacao", new Importacao());
        
        // Estatísticas para o dashboard
        model.addAttribute("totalImportacoes", importacaoService.contarTotal());
        model.addAttribute("pendentes", importacaoService.contarPorStatus("Pendente"));
        model.addAttribute("emAndamento", importacaoService.contarPorStatus("Em Andamento"));
        model.addAttribute("concluidas", importacaoService.contarPorStatus("Concluída"));
        
        return "importacoes";
    }
    
    // Salvar nova importação
    @PostMapping("/importacoes/salvar")
    public String salvarImportacao(@ModelAttribute Importacao importacao, 
                                 RedirectAttributes redirectAttributes) {
        try {
            importacaoService.salvar(importacao);
            redirectAttributes.addFlashAttribute("mensagemSucesso", 
                "Importação cadastrada com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagemErro", 
                "Erro ao cadastrar importação: " + e.getMessage());
        }
        return "redirect:/";
    }
    
    // Página para editar importação
    @GetMapping("/importacoes/editar/{id}")
    public String editarImportacao(@PathVariable Long id, Model model, 
                                 RedirectAttributes redirectAttributes) {
        Optional<Importacao> importacaoOpt = importacaoService.buscarPorId(id);
        if (importacaoOpt.isPresent()) {
            model.addAttribute("importacao", importacaoOpt.get());
            return "editar-importacao";
        } else {
            redirectAttributes.addFlashAttribute("mensagemErro", 
                "Importação não encontrada!");
            return "redirect:/";
        }
    }
    
    // Atualizar importação
    @PostMapping("/importacoes/atualizar")
    public String atualizarImportacao(@ModelAttribute Importacao importacao, 
                                    RedirectAttributes redirectAttributes) {
        try {
            importacaoService.atualizar(importacao);
            redirectAttributes.addFlashAttribute("mensagemSucesso", 
                "Importação atualizada com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagemErro", 
                "Erro ao atualizar importação: " + e.getMessage());
        }
        return "redirect:/";
    }
    
    // Deletar importação
    @PostMapping("/importacoes/deletar/{id}")
    public String deletarImportacao(@PathVariable Long id, 
                                  RedirectAttributes redirectAttributes) {
        try {
            boolean deletado = importacaoService.deletar(id);
            if (deletado) {
                redirectAttributes.addFlashAttribute("mensagemSucesso", 
                    "Importação removida com sucesso!");
            } else {
                redirectAttributes.addFlashAttribute("mensagemErro", 
                    "Importação não encontrada!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagemErro", 
                "Erro ao remover importação: " + e.getMessage());
        }
        return "redirect:/";
    }
    

    // Atualizar status 
    @PostMapping("/importacoes/status/{id}")
    public String atualizarStatus(@PathVariable Long id, 
                                @RequestParam String novoStatus,
                                RedirectAttributes redirectAttributes) {
        try {
            importacaoService.atualizarStatus(id, novoStatus);
            redirectAttributes.addFlashAttribute("mensagemSucesso", 
                "Status atualizado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensagemErro", 
                "Erro ao atualizar status: " + e.getMessage());
        }
        return "redirect:/";
    }
    
    // Buscar importações por filtros
    @GetMapping("/importacoes/buscar")
    public String buscarImportacoes(@RequestParam(required = false) String status,
                                  @RequestParam(required = false) String origem,
                                  @RequestParam(required = false) String descricao,
                                  Model model) {
        List<Importacao> importacoes;
        
        if (descricao != null && !descricao.isEmpty()) {
            importacoes = importacaoService.buscarPorDescricao(descricao);
        } else if (status != null && !status.isEmpty()) {
            importacoes = importacaoService.buscarPorStatus(status);
        } else if (origem != null && !origem.isEmpty()) {
            importacoes = importacaoService.buscarPorOrigem(origem);
        } else {
            importacoes = importacaoService.listarTodas();
        }
        
        model.addAttribute("importacoes", importacoes);
        model.addAttribute("novaImportacao", new Importacao());
        model.addAttribute("filtroStatus", status);
        model.addAttribute("filtroOrigem", origem);
        model.addAttribute("filtroDescricao", descricao);
        
        return "importacoes";
    }
}