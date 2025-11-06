package in.nareshit.ankit.entity;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="app_doc_tab")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Appointment {

	  @Column(name="app_id_col")
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private Long id;
	  
	  
	  @ManyToOne
	  @JoinColumn(name="app_doc_id_fk_col")
	  private Doctor doctor;
	  
	  
	  
	  @Column(name="app_dte_col")
	  @DateTimeFormat(pattern = "MM/dd/yyyy")
	  @Temporal(TemporalType.DATE)
	  private Date date;
	  @Column(name="app_slot_col")
	  private Integer noOfSlot;
	  @Column(name="app_detail_col")
	  private String details;
	  @Column(name="app_amt_col")
	  private Double fee;
	  
	  
	
}
