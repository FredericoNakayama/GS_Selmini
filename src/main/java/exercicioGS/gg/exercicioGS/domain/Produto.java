package exercicioGS.gg.exercicioGS.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "JAVA_PRODUTO")
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "NOME", nullable = false, length = 120)
    private String nome;

    @Column(name = "PRECO", nullable = false, length = 50)
    private Double preco;

    @Column(name = "ESTOQUE", nullable = false, length = 120)
    private Integer estoque;
}
