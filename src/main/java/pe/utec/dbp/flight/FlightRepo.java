
package pe.utec.dbp.flight;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FlightRepo extends JpaRepository<Flight, String>, JpaSpecificationExecutor<Flight> { }
