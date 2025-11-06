package in.nareshit.ankit.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.nareshit.ankit.constants.UserRoles;
import in.nareshit.ankit.entity.Doctor;
import in.nareshit.ankit.entity.User;
import in.nareshit.ankit.exception.DoctorNotFoudException;
import in.nareshit.ankit.repo.DoctorRepository;
import in.nareshit.ankit.util.EmailUtil;
import in.nareshit.ankit.util.UserUtil;

@Service
public class DoctorServiceImpl implements IDoctorService {

	@Autowired
	private DoctorRepository repo;
	@Autowired
	private IUserService userService;

	@Autowired
	private UserUtil util;

	@Autowired
	private EmailUtil mailUtil;

	public Long saveDoctor(Doctor doc) {

		Long id = repo.save(doc).getId();
		if (id != null) {

			User user = new User();
			String pwd = util.genPwd();
			user.setDisplayName(doc.getFirstName() + "  " + doc.getLastName());
			user.setUsername(doc.getEmail());
			user.setPassword(pwd);
			user.setRole(UserRoles.DOCTOR.name());

			Long genid = userService.saveUser(user);

			if (genid != null) {
				new Thread(new Runnable() {

					public void run() {
						String text = "name is " + doc.getEmail() + " Password is " + pwd;
						mailUtil.send(doc.getEmail(), "DOCTOR ADDED", text);

					}
				}).start();

			}

		}
		return id;

	}

	public List<Doctor> getAllDoctor() {

		return repo.findAll();
	}

	public void removeDoctor(Long id) {
		repo.delete(getOneDoctor(id));

	}

	@Override
	public Doctor getOneDoctor(Long id) {

		return repo.findById(id).orElseThrow(() -> new DoctorNotFoudException(id + "not exist"));
	}

	public void updateDoctor(Doctor doc) {
		if (repo.existsById(doc.getId()))
			repo.save(doc);
		else
			throw new DoctorNotFoudException(doc.getId() + "not exist");

	}

	@Override
	public Map<Long, String> getDoctorIdAndname() {
		List<Object[]> list = repo.getdocIdAndName();

		 return list.stream().collect(Collectors.toMap(ob -> Long.valueOf(ob[0].toString()),
				ob -> ob[1].toString() + " " + ob[2].toString()));

	}
	@Override
	public List<Doctor> findDoctorBySpecName(Long specId) {
		// TODO Auto-generated method stub
		return repo.findDoctorBySpecName(specId);
	}
	
	

}
