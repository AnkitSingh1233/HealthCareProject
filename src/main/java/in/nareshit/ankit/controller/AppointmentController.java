package in.nareshit.ankit.controller;

import java.security.Principal;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import in.nareshit.ankit.entity.Appointment;
import in.nareshit.ankit.entity.Doctor;
import in.nareshit.ankit.service.IAppontmentService;
import in.nareshit.ankit.service.IDoctorService;
import in.nareshit.ankit.service.ISpecializationService;

@Controller
@RequestMapping("/appointment")
public class AppointmentController {
	@Autowired
	private IAppontmentService service;
	@Autowired
	private IDoctorService doctorService;
	
	@Autowired
	private ISpecializationService specializationService;
	
	private void commonUi(Model model) {
		
		model.addAttribute("doctors",doctorService.getDoctorIdAndname());
	}
	
	
	@GetMapping("/register")
	public String showForm(@RequestParam(value = "message",required = false) String message, Model model) {
		model.addAttribute("message", message);
		commonUi(model);
	    return "AppointmentRegister";

	}
	@PostMapping("/save")
	public String save(@ModelAttribute Appointment app, RedirectAttributes attribute,Model model) {
		Long id = service.saveAppointment(app);
		attribute.addAttribute("message", id + "is created");
		commonUi(model);
		return "redirect:register";

	}
	
	@GetMapping("/all")
	public String getAllAppointment(@RequestParam(required = false,value= "message") String message,
			Model model
			) {
		
		                   List<Appointment> list  =service.getAllAppointment();
		                   model.addAttribute("list",list);
		                   model.addAttribute("message",message);
		                   return "AppointmentData";
		                   
	}
	
	@GetMapping("/view")
	public String viewSlot(Model model,@RequestParam(required = false,defaultValue = "0") Long specId) {
		
	Map<Long,String> specMap	=specializationService.getspecIdAndName();
	model.addAttribute("specialations",specMap);	
	List<Doctor> docList=null;
	String message=null;
	
	if(specId<=0) {
		 docList=doctorService.getAllDoctor();
		 message="Result All Doctors";
	}
	else {

		 docList=doctorService.findDoctorBySpecName(specId);
		 message="Result:::"+ specializationService.getOneSpecialization(specId).getSpecName() +"Doctors";
		 
		 
	}
	model.addAttribute("docList", docList);
	
	model.addAttribute("message", message);
	return "AppointmentSearch";
	}
	
	@GetMapping("/viewSlot")
	public String showSlot(@RequestParam Long id,
			Model model
			
			) {
		
		           List<Object[]> list  =service.getAppointmentsByDoctor(id);
		model.addAttribute("list",list);
		  Doctor doctor  =doctorService.getOneDoctor(id);           
		  model.addAttribute("message","Result Showing For "+doctor.getFirstName()+"  "+doctor.getLastName());
		
		return "AppointmentSlots";
		
	}
	
	@GetMapping("/currentData")
	public String getCurrentAppointment(Principal p,
			Model model
			) {
		
		                   List<Object[]> list =service.getAppointmentsByDoctorEmail(p.getName());
		                   model.addAttribute("list",list);
		                  
		                  return "AppointmentForDoctor";
		                   
	}
	
	
}
