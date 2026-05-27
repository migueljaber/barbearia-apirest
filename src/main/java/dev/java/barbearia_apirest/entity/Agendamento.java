package dev.java.barbearia_apirest.entity;

import dev.java.barbearia_apirest.enums.StatusAgendamento;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_agendamentos")
@Getter
@Setter
@NoArgsConstructor
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "id_barbeiro", nullable = false)
    private Barbeiro barbeiro;

    @ManyToOne
    @JoinColumn(name = "id_servico", nullable = false)
    private Servico servico;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    private String observacao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Setter(AccessLevel.NONE)
    private StatusAgendamento status = StatusAgendamento.AGENDADO;

    @Setter(AccessLevel.NONE)
    @Column(nullable = false)
    private LocalDateTime dataCriacao;

    public Agendamento(Cliente cliente, Barbeiro barbeiro, Servico servico, LocalDateTime dataHora, String observacao) {
        this.cliente = cliente;
        this.barbeiro = barbeiro;
        this.servico = servico;
        this.dataHora = dataHora;
        this.observacao = observacao;
    }

    @PrePersist
    public void definirDataCriacao(){
        this.dataCriacao = LocalDateTime.now();
    }

    public void cancelar(){
        this.status = StatusAgendamento.CANCELADO;
    }
    public void concluir(){
        this.status = StatusAgendamento.CONCLUIDO;
    }
    public void marcarNaoCompareceu(){
        this.status = StatusAgendamento.NAO_COMPARECEU;
    }

}
