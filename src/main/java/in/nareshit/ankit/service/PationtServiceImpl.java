package in.nareshit.ankit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.nareshit.ankit.constants.UserRoles;
import in.nareshit.ankit.entity.Patient;
import in.nareshit.ankit.entity.User;
import in.nareshit.ankit.exception.DoctorNotFoudException;
import in.nareshit.ankit.exception.PatientNotFoudException;
import in.nareshit.ankit.repo.IPatientRepository;
import in.nareshit.ankit.util.EmailUtil;
import in.nareshit.ankit.util.UserUtil;

@Service
public class PationtServiceImpl implements IPatientService {

	@Autowired
	private IPatientRepository repo;
	
	@Autowired
	private IUserService userService;
	
	@Autowired
	private UserUtil util;
	@Autowired
	private EmailUtil mailUtil;
	
	@Override
	public Long savePatient(Patient pat) {
	
		 Long id= repo.save(pat).getId();
			if(id!=null) {
				
				User user=new User();
				String pwd=util.genPwd();
				user.setDisplayName(pat.getFirstName()+"  "+pat.getLastName());
				user.setUsername(pat.getEmail());
				user.setPassword(pwd);
				user.setRole(UserRoles.PATIENT.name());
			Long genid=	userService.saveUser(user);
			
			if(genid!=null) {
				new Thread(new Runnable() {
					
			
					public void run() {
						String text="name is "+pat.getEmail()+" Password is "+pwd;
						mailUtil.send(pat.getEmail(),"PATIENT ADDED",text); 
								
					}
				}).start();
				
			}
			
			
			
				
			}
			return id;
	}

	@Override
	public List<Patient> getAllPatient() {
	             return   repo.findAll();

	}

	@Override
	public void removePatient(Long id) {
	    repo.delete(getOnePatient(id));

	}

	@Override
	public Patient getOnePatient(Long id) {

	return	repo.findById(id).orElseThrow(()->new PatientNotFoudException(id+"not exist"));
		
	}

	@Override
	public void updatePatient(Patient pat) {
			if(repo.existsById(pat.getId())) 
	          repo.save(pat);
		else
			throw new PatientNotFoudException(pat.getId()+"not exist");

	}
	@Override
	public Patient getOneEmail(String email) {
		// TODO Auto-generated method stub
		return repo.findByEmail(email).get();
	}
	
	

}
