package exercicioGS.gg.exercicioGS.repository;

import exercicioGS.gg.exercicioGS.domain.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto,Long> {
}
