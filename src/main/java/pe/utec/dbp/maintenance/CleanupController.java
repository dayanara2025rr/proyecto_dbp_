
package pe.utec.dbp.maintenance;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

@RestController
public class CleanupController {
    private final List<JpaRepository<?, ?>> repos;
    @Autowired
    public CleanupController(List<JpaRepository<?, ?>> repos) { this.repos = repos; }

    @DeleteMapping("/cleanup")
    @Transactional
    public ResponseEntity<Void> cleanup() {
        repos.forEach(JpaRepository::deleteAll);
        return ResponseEntity.noContent().build();
    }
}
