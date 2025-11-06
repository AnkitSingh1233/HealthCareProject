package in.nareshit.ankit.controller;

import java.lang.ProcessBuilder.Redirect;
import java.security.Principal;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.nareshit.ankit.entity.User;
import in.nareshit.ankit.service.IUserService;

@Controller
@RequestMapping("/user")
public class UserController {

	@Autowired
	private IUserService service;

	@GetMapping("/login")
	public String showLogin() {

		return "UserLogin";
	}
	
	@GetMapping("/profile")
	public String showProfile() {

		return "UserProfile";
	}
	
	

	@GetMapping("/setup")
	public String setUp(HttpSession session, Principal p) {

        String userName = p.getName();
		User user = service.findByUsername(userName).get();
        session.setAttribute("userOb", user);

		return "userHome";
	}
	
	@GetMapping("/showPwdUpdate")
	public String showPwdUpdate() {

		return "userPwdUpdate";
	}
	
	
	
	@PostMapping("/pwdUpdate")
	public String pwdUpdate(@RequestParam String password,
			HttpSession session,Model model) {
 	          User user= (User) session.getAttribute("userOb");
		                    Long userId   = user.getId();
		                    service.updateUserPwd(password, userId);
		                    model.addAttribute("message","Password is Update");
		                    
		return "userPwdUpdate";
	}
	

}
