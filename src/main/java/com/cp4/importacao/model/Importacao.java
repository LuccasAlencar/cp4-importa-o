package com.cp4.importacao.model;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "importacoes")
public class Importacao {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String descricao;
    
    @Column(nullable = false)
    private String origem;
    
    @Column(nullable = false)
    private String status;
    
    @Column(name = "data_entrada", nullable = false)
    private LocalDateTime dataEntrada;
    
    // Construtor padrão
    public Importacao() {
        this.dataEntrada = LocalDateTime.now();
    }
    
    // Construtor com parâmetros
    public Importacao(String descricao, String origem, String status) {
        this();
        this.descricao = descricao;
        this.origem = origem;
        this.status = status;
    }
    
    // Getters e Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getOrigem() {
        return origem;
    }
    
    public void setOrigem(String origem) {
        this.origem = origem;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDateTime getDataEntrada() {
        return dataEntrada;
    }
    
    public void setDataEntrada(LocalDateTime dataEntrada) {
        this.dataEntrada = dataEntrada;
    }
    
    @Override
    public String toString() {
        return "Importacao{" +
                "id=" + id +
                ", descricao='" + descricao + '\'' +
                ", origem='" + origem + '\'' +
                ", status='" + status + '\'' +
                ", dataEntrada=" + dataEntrada +
                '}';
    }
}
