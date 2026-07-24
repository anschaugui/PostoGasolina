package posto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import posto.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
