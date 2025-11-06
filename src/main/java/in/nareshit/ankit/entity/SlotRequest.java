package in.nareshit.ankit.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="slot_req_tab"
             ,uniqueConstraints = {
            		 @UniqueConstraint(columnNames = {"app_id_fk_col","pat_id_fk_col"})
             }
		
		) 
public class SlotRequest {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="slot_id_col")
	private Long id;
	@OneToOne
	@JoinColumn(name="app_id_fk_col")
	private Appointment appointment;
	@JoinColumn(name="pat_id_fk_col")
    @OneToOne
	private Patient patient;
	@Column(name="slot_staus_col")
  private String status;
	
}
