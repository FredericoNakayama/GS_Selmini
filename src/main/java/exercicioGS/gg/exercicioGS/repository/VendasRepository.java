package exercicioGS.gg.exercicioGS.repository;

import exercicioGS.gg.exercicioGS.domain.Vendas;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VendasRepository extends JpaRepository<Vendas,Long> {
    List<Vendas> findByClienteId(Long clienteId);
    List<Vendas> findByProdutoId(Long produtoId);
}
