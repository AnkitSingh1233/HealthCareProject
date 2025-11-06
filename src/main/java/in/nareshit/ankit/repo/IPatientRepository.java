package in.nareshit.ankit.repo;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import in.nareshit.ankit.entity.Patient;

public interface IPatientRepository extends JpaRepository<Patient,Long> {
       Optional<Patient> findByEmail(String email);
}
