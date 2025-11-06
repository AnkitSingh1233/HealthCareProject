package in.nareshit.ankit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;

import org.junit.jupiter.api.ClassOrderer.OrderAnnotation;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.Rollback;

import in.nareshit.ankit.entity.Specialization;
import in.nareshit.ankit.repo.ISpecializationRepository;
@DataJpaTest(showSql = true)
@AutoConfigureTestDatabase(replace = Replace.NONE)
@Rollback(false)
@TestMethodOrder(org.junit.jupiter.api.MethodOrderer.OrderAnnotation.class)
public class SpecializationRepositoryTest {
	
	@Autowired
	private ISpecializationRepository repo;
	
	
	//Test Save Operation
	
	//@Disabled
	@Test
	@Order(1)
	  public void testsScepCreate() {
		   
		Specialization spec=new Specialization(null,"crsdl", "Cardiologists","There is an expert");
		repo.save(spec);
		assertNotNull(spec.getId(), "spec is not created");
		}
	

	@Test
	@Order(2)
	  public void testsscepFtechAll() { 
		
		   List<Specialization> list= repo.findAll();
		   assertNotNull(list);
		   if(list.isEmpty()) {
			 fail("no data exists in database");
			 
		   }
		   
		  
	  }
	 
	
	
	
	
	

}
