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
import in.nareshit.ankit.exception.DoctorNotFoudException;
import in.nareshit.ankit.service.IDoctorService;
import in.nareshit.ankit.service.ISpecializationService;
import in.nareshit.ankit.util.EmailUtil;
import lombok.Getter;

@Controller
@RequestMapping("/doctor")
public class DoctorController {

	@Autowired
	private IDoctorService service;
	@Autowired
	private EmailUtil mailUtil;

	@Autowired
	private ISpecializationService specialisationService;

	private void createDynamicUi(Model model) {
		model.addAttribute("specialations", specialisationService.getspecIdAndName());

	}

	@GetMapping("/register")
	public String showForm(@RequestParam(value = "message", required = false) String message, Model model) {
		model.addAttribute("message", message);
		createDynamicUi(model);
		return "DoctorRegister";

	}

	@PostMapping("/save")
	public String save(@ModelAttribute Doctor doc, RedirectAttributes attribute) {
		   Long id = service.saveDoctor(doc);
		   String message = id + "is created";
		   attribute.addAttribute("message", message);

		if (id != null) {
			new Thread(new Runnable() {
				public void run() {
			           mailUtil.send(doc.getEmail(), "SUCESS", message,
				       new ClassPathResource("/static/myres/emawatson.jpg"));
					
				}
			}).start();
		}

		return "redirect:register";

	}

	@GetMapping("/all")
	public String display(@RequestParam(required = false, value = "message") String message, Model model) {
		List<Doctor> list = service.getAllDoctor();
		model.addAttribute("list", list);
		model.addAttribute("message", message);

		return "DoctorData";

	}

	@GetMapping("/delete")
	public String delete(@RequestParam Long id, RedirectAttributes attribute) {
		String message = null;
		try {
			service.removeDoctor(id);
			message = "Doctor removed";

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
			Doctor doc = service.getOneDoctor(id);
			model.addAttribute("doctor", doc);
			createDynamicUi(model);
			page = "DoctorEdit";

		} catch (DoctorNotFoudException e) {
			e.printStackTrace();

			attribute.addAttribute("message", e.getMessage());
			page = "redirect:all";
		}
		return page;
	}

	@GetMapping("/update")
	public String doUpdate(@ModelAttribute Doctor doc, RedirectAttributes attribute) {
		service.updateDoctor(doc);
		attribute.addAttribute("message", doc.getId() + " is update");
		return "redirect:all";
	}

}
