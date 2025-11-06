package in.nareshit.ankit.entity;

import java.util.Date;
import java.util.Set;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "patient_tab")
@AllArgsConstructor
@NoArgsConstructor
public class Patient {

	@Id
	@GeneratedValue
	@Column(name = "id")
	private Long id;

	@Column(name = "pat_first_name_col")
	private String firstName;
	@Column(name = "pat_last_name_col")
	private String lastName;
	@Column(name = "pat_gender_col")
	private String gender;
	@Column(name = "pat_mobile_col")
	private String mobile;
	
	@Column(name="pat_email_col")
	private String email;
	
	
	@Column(name = "pat_dob_col")
	@DateTimeFormat(iso=ISO.DATE)
	@Temporal(TemporalType.DATE)
	private Date dateOfBirth;

	@Column(name = "pat_ms_col")
	private String marialStatus;

	@Column(name = "pat_pa_col")
	private String presentAddr;

	@Column(name = "pat_ca_col")
	private String CommAddr;
	
	
	@ElementCollection
	@CollectionTable(
			name="pat_mh_tab",
			joinColumns = @JoinColumn(name="pat_mh_tab_fk")
			)

	@Column(name = "pat_mh_col")
	private Set<String> mediHistory;
	
	@Column(name = "pat_io_col")
	private String ifOther;
	@Column(name = "pat_note_col")
	private String note;



}
