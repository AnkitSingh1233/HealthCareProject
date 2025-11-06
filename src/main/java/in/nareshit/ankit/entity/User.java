package in.nareshit.ankit.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="user_tab")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="user_id_col")
	  private Long id;
	@Column(name="user_display_name_col")
	private String displayName;
	
	@Column(name="user_user_name_col")
	private String username;
	
	@Column(name="user_pwd_col")
	private String password;
	
	@Column(name="user_role_col")
	private String role;
	
}
