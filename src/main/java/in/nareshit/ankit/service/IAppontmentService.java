package in.nareshit.ankit.service;
import java.util.List;
import in.nareshit.ankit.entity.Appointment;

public interface IAppontmentService {
	
	  public  Long saveAppointment(Appointment app);
	  public List<Appointment> getAllAppointment();
	   public void removeAppointment(Long id);
	    public Appointment getOneAppointment(Long id);
	    public void updateAppointment(Appointment app);
	    public List<Object[]> getAppointmentsByDoctor(Long docId);
		public List<Object[]> getAppointmentsByDoctorEmail(String username);
		void   updateSlotCountForAppointment(Long id,int count);
			
		
		
}
