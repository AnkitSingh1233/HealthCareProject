package in.nareshit.ankit.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import in.nareshit.ankit.entity.User;

public interface IUserRepository extends JpaRepository<User,Long> {

	      Optional<User>  findByUsername(String username);
	      
	    
	      @Modifying
	      @Query("UPDATE User SET password=:encPwd WHERE id=:userId")
	      public void updateUserPwd(String encPwd,Long userId);
}
