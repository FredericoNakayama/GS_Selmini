package exercicioGS.gg.exercicioGS.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "JAVA_VENDAS")

public class Vendas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_CLIENTE", nullable = false, foreignKey = @ForeignKey(name = "FK_VENDAS_CLIENTE"))
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_PRODUTO", nullable = false, foreignKey = @ForeignKey(name = "FK_VENDAS_PRODUTO"))
    private Produto produto;

    @Column(name = "QUANTIDADE", nullable = false, length = 120)
    private Integer quantidade;

    @Column(name = "PRECO_UNITARIO", nullable = false, length = 50)
    private Double precoUnitario;

    @Column(name = "TOTAL", nullable = false, length = 50)
    private Double total;

    @Column(name = "DATA_VENDA", nullable = false)
    private LocalDate dataVenda;
}

