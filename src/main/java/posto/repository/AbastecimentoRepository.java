package posto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import posto.entity.Abastecimento;

public interface AbastecimentoRepository extends JpaRepository<Abastecimento, Long> {
}
