package in.nareshit.ankit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import in.nareshit.ankit.entity.Specialization;

public interface ISpecializationRepository extends JpaRepository<Specialization, Long>{
  
	@Query("SELECT COUNT(specCode) From Specialization WHERE specCode=:specCode")
	 public Integer getSpecCodeCount(String specCode);
	
	@Query("SELECT COUNT(specCode) From Specialization WHERE specCode=:specCode AND id!=:id")
	 public Integer getSpecCodeCountForEdit(String specCode,Long id);
	
	@Query("SELECT id,specName From  Specialization ")
	public List<Object[]> getspecIdAndName();
	
	  
}
