package exercicioGS.gg.exercicioGS.web.dto;

import exercicioGS.gg.exercicioGS.domain.Cliente;
import exercicioGS.gg.exercicioGS.domain.Produto;
import lombok.Data;

import java.time.LocalDate;

@Data
public class VendasDTO {
    private Long id;
    private Cliente idCliente;
    private Produto idProduto;
    private Integer quantidade;
    private Double precoUnitario;
    private Double total;
    private LocalDate dataVenda;
}
