package in.nareshit.ankit.controller;

import java.security.Principal;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.nareshit.ankit.entity.Appointment;
import in.nareshit.ankit.entity.Patient;
import in.nareshit.ankit.entity.SlotRequest;
import in.nareshit.ankit.entity.User;
import in.nareshit.ankit.service.IAppontmentService;
import in.nareshit.ankit.service.IPatientService;
import in.nareshit.ankit.service.ISlotRequestService;

@Controller
@RequestMapping("/slots")
public class SlotRequestController {
	
	@Autowired
	  private IAppontmentService service;
	
	@Autowired
	  private ISlotRequestService slotService;
	
	
	@Autowired
	private IPatientService patientService;
	
	@GetMapping("/book")
	public String bookSlot(@RequestParam Long appid,
			HttpSession session,Model model
			) {
		
		 Appointment app  =service.getOneAppointment(appid);
		 
		 User user= (User) session.getAttribute("userOb");
         String email   = user.getUsername();
	Patient patient	= patientService.getOneEmail(email);
		 
		 SlotRequest sr=new SlotRequest();
		 sr.setAppointment(app);
		 sr.setPatient(patient);
		 sr.setStatus("PENDING");
		 try {
		

			 slotService.saveSlotRequest(sr);
			 SimpleDateFormat sdf=new SimpleDateFormat("dd/MMM/yyyy");
			 String appDate=sdf.format(app.getDate());
			 
			 String message=  "Patient  "+(patient.getFirstName()+"   "+patient.getLastName())
			 +" Request For Doctor  "+app.getDoctor().getFirstName()+" "+app.getDoctor().getLastName()
			 +", on Date "+appDate +", Submitted with status "+sr.getStatus();
			 
			 model.addAttribute("message",message);
	           
			 
		} catch (Exception e) {
			
			e.printStackTrace();
			 model.addAttribute("message","BOOKING REQUEST ALREADY MADE FOR THIS APPOINTMENT/DATE");
          
		}
		 
		 
		 
		return "SlotRequestMessage";
				
				
	}
	
	
	@GetMapping("/all")
	public String viewAllReq(Model model) {
		List<SlotRequest> list    =  slotService.getAllSlotRequest();
		model.addAttribute("list",list);
		return "SlotRequestData";
		
	}	
	
	@GetMapping("/patient")
	public String viewMyReq(Model model,Principal principal) {
		String email  =  principal.getName();
		List<SlotRequest> list    =  slotService.viewSlotsByPatientMail(email);
		model.addAttribute("list",list);
		return "SlotRequestDataPatient";
		
	}	
	
	
	
	
	
	
	
	@GetMapping("/accept")
	  public String updateSlotUpdate(@RequestParam Long id) {
		slotService.updateSlotRequestStatus(id,"ACCEPTED");
		SlotRequest sr= slotService.getOneSlotRequest(id);
		if(sr.getStatus().equals("ACCEPTED")) {
			 service.updateSlotCountForAppointment(sr.getAppointment().getId(),-1);
		}
		return "redirect:all";
	}
	@GetMapping("/reject")
	  public String updateSlotReject(@RequestParam Long id) {
		slotService.updateSlotRequestStatus(id, "REJECTED");
		return "redirect:all";
	}
	
	
     @GetMapping("/cancel")
	  public String cancelSlotReject(@RequestParam Long id) {
		   SlotRequest sr= slotService.getOneSlotRequest(id);
		     if(sr.getStatus().equals("ACCEPTED")) {
			 slotService.updateSlotRequestStatus(id, "CANCELLED");
		    service.updateSlotCountForAppointment(sr.getAppointment().getId(),1);
		}
		return "redirect:all";
	}
	
}
