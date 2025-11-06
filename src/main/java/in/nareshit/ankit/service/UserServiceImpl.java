package in.nareshit.ankit.service;

import java.util.Collections;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.nareshit.ankit.entity.User;
import in.nareshit.ankit.repo.IUserRepository;

@Service
public class UserServiceImpl implements IUserService,UserDetailsService {
	@Autowired
  IUserRepository repo;
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	
	@Override
	public Long saveUser(User user) {
		
		String pwd=user.getPassword();
         String encPwd= passwordEncoder.encode(pwd);
         user.setPassword(encPwd);
		return  repo.save(user).getId();
	}

	@Override
	public Optional<User> findByUsername(String username) {
		// TODO Auto-generated method stub
		return repo.findByUsername(username);
	}
	
	//@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		            Optional<User> opt = findByUsername(username);
		if(!opt.isPresent()){
			throw new UsernameNotFoundException(username);
		}
		else {
			User user=opt.get();
		   return new org.springframework.security.core.userdetails.User(user.getUsername(),
				user.getPassword(), 
				Collections.singletonList(  new SimpleGrantedAuthority(user.getRole()))
				   
				   );
		}
	}
	
	@Override
	@Transactional
	public void updateUserPwd(String pwd, Long userId) {
		                 String encPwd   = passwordEncoder.encode(pwd);
		                 repo.updateUserPwd(encPwd, userId);
		
	}

}
