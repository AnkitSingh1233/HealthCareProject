package in.nareshit.ankit.service;

import java.util.Optional;

import in.nareshit.ankit.entity.User;

public interface IUserService {

	
	
	public  Long saveUser(User user);
	  
	Optional<User> findByUsername(String username);
	
	  public void updateUserPwd(String pwd,Long userId);
	
}
