package in.nareshit.ankit.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.nareshit.ankit.constants.UserRoles;
import in.nareshit.ankit.entity.User;
import in.nareshit.ankit.service.IUserService;
import in.nareshit.ankit.util.EmailUtil;
import in.nareshit.ankit.util.UserUtil;

@Component
public class MasterAccountSetUpRunner implements CommandLineRunner {

	 @Value("${master.user.name}")
	private String displayName;

	 @Value("${master.user.email}")
	private String username;

	@Autowired
	private IUserService userService;

	@Autowired
	private UserUtil util;

	@Autowired
	private EmailUtil mailUtil;

	@Override
	public void run(String... args) throws Exception {
     if(!userService.findByUsername(username).isPresent()) {
    	 User user=new User();
    	 String pwd=util.genPwd();
    	 user.setDisplayName(displayName);
    	 user.setUsername(username);
    	 user.setPassword(pwd);
    	 user.setRole(UserRoles.ADMIN.name());
    	Long genid= userService.saveUser(user); 
    	 
    		if (genid != null) {
				new Thread(new Runnable() {

					public void run() {
						String text = "name is " + username + " Password is " + pwd;
						mailUtil.send(username, "ADMIN ADDED", text);

					}
				}).start();


   }

	}

	}
}