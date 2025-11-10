package exercicioGS.gg.exercicioGS.repository;

import exercicioGS.gg.exercicioGS.domain.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente,Long> {
}
