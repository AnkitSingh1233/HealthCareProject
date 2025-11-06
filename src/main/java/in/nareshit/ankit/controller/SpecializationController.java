package in.nareshit.ankit.controller;

import java.lang.ProcessBuilder.Redirect;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import in.nareshit.ankit.entity.Specialization;
import in.nareshit.ankit.exception.SpecializationNotFoundException;
import in.nareshit.ankit.service.ISpecializationService;
import in.nareshit.ankit.view.SpecializationExcelView;
import lombok.Getter;

@Controller
@RequestMapping("/spec")
public class SpecializationController {

	@Autowired
	private ISpecializationService service;

	@GetMapping("register")
	public String displayregister() {
		return "SpecializationRegister";

	}

	@PostMapping("/save")
	public String saveForm(@ModelAttribute Specialization spec, Model model) {
		long id = service.saveSpecialization(spec);
		String message = "Employee is created " + id;
		model.addAttribute("message", message);

		return "SpecializationRegister";

	}

	@GetMapping("/all")
	public String viewAll(Model model, @RequestParam(value = "message", required = false) String message) {
		List<Specialization> list = service.getAllSpecialization();
		model.addAttribute("list", list);
		model.addAttribute("message", message);
		return "SpecializationData";

	}

	@GetMapping("/delete")
	public String deleteData(@RequestParam Long id, RedirectAttributes attribute) {

		try {

			service.removeSpecialization(id);
			attribute.addAttribute("message", "Record (" + id + ") is removed");

		} catch (SpecializationNotFoundException e) {

			attribute.addAttribute("message", e.getMessage());
		}
		return "redirect:all";
	}

	@GetMapping("/edit")
	public String edidData(@RequestParam Long id, Model model, RedirectAttributes attribute) {
		String page = "";

		try {

			Specialization spec = service.getOneSpecialization(id);
			model.addAttribute("specialization", spec);
			page = "SpecializationEdit";

		} catch (SpecializationNotFoundException e) {
			attribute.addAttribute("message", e.getMessage());
			page = "redirect:all";
		}
		return page;
	}

	@PostMapping("/update")
	public String updateData(@ModelAttribute Specialization spec, RedirectAttributes attribute) {
		service.updateSpecialization(spec);

		attribute.addAttribute("message", "Record (" + spec.getId() + ") is updated");

		return "redirect:all";

	}

	@GetMapping("/checkCode")
	@ResponseBody
	public String validateSpecCode(@RequestParam String code,@RequestParam Long id) {
		String message = "";

		if (id==0&&service.isSpecCodeExist(code)) {
			message = code + " already exist";
		}
		else if(id!=0&&service.isSpecCodeExistForEdit(code, id)){
			
			message=code+", already exist";
		}
		
		
		return message;
	}

	@GetMapping("/excel")
	public ModelAndView exportExcel() {
		ModelAndView m = new ModelAndView();
		m.setView(new SpecializationExcelView());

		List<Specialization> list = service.getAllSpecialization();
		m.addObject("list", list);

		return m;

	}

}
