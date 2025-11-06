package in.nareshit.ankit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import in.nareshit.ankit.entity.Doctor;
import in.nareshit.ankit.entity.Patient;
import in.nareshit.ankit.exception.DoctorNotFoudException;
import in.nareshit.ankit.service.IPatientService;
import in.nareshit.ankit.util.EmailUtil;

@Controller
@RequestMapping("/patient")
public class PatientController {

	@Autowired
	private IPatientService service;

	@Autowired
	private EmailUtil mailUtil;

	@GetMapping("/register")
	public String showForm(@RequestParam(value = "message", required = false) String message, Model model) {
		model.addAttribute("message", message);
		return "PatientRegister";

	}

	@PostMapping("/save")
	public String save(@ModelAttribute Patient pat, RedirectAttributes attribute) {
		Long id = service.savePatient(pat);

		String message = id + "is created";
		attribute.addAttribute("message", message);
		if (id != null) {
			new Thread(new Runnable() {
				public void run() {

					mailUtil.send(pat.getEmail(), "SUCESS", message,
							new ClassPathResource("/static/myres/emawatson.jpg"));

				}
			}).start();

		}

		return "redirect:register";

	}

	@GetMapping("/all")
	public String display(@RequestParam(required = false, value = "message") String message, Model model) {
		List<Patient> list = service.getAllPatient();
		model.addAttribute("list", list);
		model.addAttribute("message", message);
		return "PatientData";

	}

	@GetMapping("/delete")
	public String delete(@RequestParam Long id, RedirectAttributes attribute) {
		String message = null;
		try {
			service.removePatient(id);
			message = "Patient removed";

		} catch (DoctorNotFoudException e) {
			e.printStackTrace();
			message = e.getMessage();
		}
		attribute.addAttribute("message", message);
		return "redirect:all";

	}

	@GetMapping("/edit")
	public String edit(@RequestParam Long id, RedirectAttributes attribute, Model model) {
		String page = null;
		try {
			Patient pat = service.getOnePatient(id);
			model.addAttribute("patient", pat);
			page = "PatientEdit";

		} catch (DoctorNotFoudException e) {
			e.printStackTrace();

			attribute.addAttribute("message", e.getMessage());
			page = "redirect:all";
		}
		return page;
	}

	@GetMapping("/update")
	public String doUpdate(@ModelAttribute Patient pat, RedirectAttributes attribute) {
		service.updatePatient(pat);
		attribute.addAttribute("message", pat.getId() + " is update");
		return "redirect:all";
	}

}
