package in.nareshit.ankit.service;

import java.util.List;

import in.nareshit.ankit.entity.Patient;

public interface IPatientService {
	  public  Long savePatient(Patient pat);
	    public List<Patient> getAllPatient();
	    public void removePatient(Long id);
	    public Patient getOnePatient(Long id);
	    public void updatePatient(Patient pat);
	    
	    public Patient getOneEmail(String email);
	    
	    
	

}
