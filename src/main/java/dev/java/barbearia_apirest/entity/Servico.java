package dev.java.barbearia_apirest.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "tb_servicos")
@Getter
@Setter
@NoArgsConstructor
public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String descricao;

    @Column(nullable = false)
    private BigDecimal preco;

    @Column(nullable = false)
    private Integer duracaoEmMinutos;

    @Setter(AccessLevel.NONE)
    @Column(nullable = false)
    private boolean ativo = true;

    public Servico(String nome, String descricao, BigDecimal preco, Integer duracaoEmMinutos) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void inativar(){
        this.ativo = false;
    }

    public void ativar(){
        this.ativo = true;
    }

}
