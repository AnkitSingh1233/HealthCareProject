package in.nareshit.ankit.repo;

import java.util.List;
import javax.print.Doc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import in.nareshit.ankit.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {

    @Query("SELECT id,firstName,lastName From Doctor")
	public List<Object[]> getdocIdAndName();
	
	@Query("SELECT doct FROM Doctor doct INNER JOIN doct. specialization as spec WHERE spec.id =:specId")
	public List<Doctor> findDoctorBySpecName(Long specId); 
	
}
