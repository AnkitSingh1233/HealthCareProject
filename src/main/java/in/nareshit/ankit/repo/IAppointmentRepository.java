package in.nareshit.ankit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import in.nareshit.ankit.entity.Appointment;

public interface IAppointmentRepository extends JpaRepository<Appointment, Long> {

	
	@Query("select aptm.date,aptm.noOfSlot,aptm.fee,aptm.id FROM Appointment aptm INNER JOIN  aptm.doctor as doc WHERE doc.id=:docId AND aptm.noOfSlot>0")
	public List<Object[]> getAppointmentsByDoctor(Long docId);
	
	@Query("select aptm.date,aptm.noOfSlot,aptm.fee,aptm.details FROM Appointment aptm INNER JOIN  aptm.doctor as doc WHERE doc.email=:username AND aptm.noOfSlot>0")
	public List<Object[]> getAppointmentsByDoctorEmail(String username);

	@Modifying
	@Query("UPDATE Appointment SET noOfSlot=noOfSlot+:count WHERE id=:id")
	  void   updateSlotCountForAppointment(Long id,int count);
	
	
	
}
