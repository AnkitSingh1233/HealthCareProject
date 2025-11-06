package in.nareshit.ankit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.nareshit.ankit.entity.Appointment;
import in.nareshit.ankit.exception.AppointmentNotFoudException;
import in.nareshit.ankit.exception.DoctorNotFoudException;
import in.nareshit.ankit.repo.IAppointmentRepository;

@Service
public class AppontmentServiceImpl implements IAppontmentService {

	@Autowired
	  private IAppointmentRepository repo;
	
	@Override
	public Long saveAppointment(Appointment app) {
	return repo.save(app).getId();
	}

	@Override
	public List<Appointment> getAllAppointment() {
		
		return repo.findAll();
	}

	@Override
	public void removeAppointment(Long id) {
          repo.delete(getOneAppointment(id));
		
	}

	@Override
	public Appointment getOneAppointment(Long id) {
		return repo.findById(id).orElseThrow(()->new AppointmentNotFoudException(id+"not exist"));
	}

	@Override
	public void updateAppointment(Appointment app) {
		
		if(repo.existsById(app.getId())) 
	          repo.save(app);
		else
			throw new AppointmentNotFoudException(app.getId()+"not exist");

	}
	
	@Override
	public List<Object[]> getAppointmentsByDoctor(Long docId) {
		return	repo.getAppointmentsByDoctor(docId);
}
	
	@Override
	public List<Object[]> getAppointmentsByDoctorEmail(String username) {
		return repo.getAppointmentsByDoctorEmail(username);
	}
	
	@Transactional
	public void updateSlotCountForAppointment(Long id, int count) {
	     repo.updateSlotCountForAppointment(id, count);
	}
	

}
