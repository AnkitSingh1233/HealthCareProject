package in.nareshit.ankit.service;


import java.util.List;

import in.nareshit.ankit.entity.SlotRequest;

public interface ISlotRequestService {
	
Long	saveSlotRequest(SlotRequest sr);
List<SlotRequest>   getAllSlotRequest();
void updateSlotRequestStatus(Long id,String status);
List<SlotRequest>  viewSlotsByPatientMail(String patientMail);
       public  SlotRequest getOneSlotRequest(Long id);  


}
