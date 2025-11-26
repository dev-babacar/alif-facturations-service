package net.atos.alif.repository;

import net.atos.alif.entities.CaisseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CaisseRepository extends JpaRepository<CaisseEntity, Long> {

	// Start user code
	
	// End user code
}
