package in.nareshit.ankit.util;

import java.util.UUID;

import org.hibernate.annotations.Comment;
import org.springframework.stereotype.Component;

@Component
public class UserUtil {
	
	public String genPwd() {
		
		return UUID.randomUUID().toString().replace("-", "").
				substring(0,8);
	}

}
