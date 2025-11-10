package exercicioGS.gg.exercicioGS.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "JAVA_CLIENTE")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CLIENTE")
    private Long id;

    @Column(name = "NOME", length = 120, nullable = false)
    private String nome;

    @Column(name = "EMAIL",  length = 120, nullable = false, unique = true)
    private String email;

    @Column(name = "TELEFONE", length = 120, nullable = true)
    private String telefone;
}
