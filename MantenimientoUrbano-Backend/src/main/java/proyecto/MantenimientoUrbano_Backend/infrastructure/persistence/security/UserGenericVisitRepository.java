package proyecto.MantenimientoUrbano_Backend.infrastructure.persistence.security;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserGenericVisitRepository extends JpaRepository<UserGenericEntityVisit, Long> {
}
