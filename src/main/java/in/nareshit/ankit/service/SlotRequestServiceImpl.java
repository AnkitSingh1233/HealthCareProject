package in.nareshit.ankit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.nareshit.ankit.entity.SlotRequest;
import in.nareshit.ankit.repo.ISlotRequestRepository;

@Service
public class SlotRequestServiceImpl implements ISlotRequestService {

	@Autowired
	  private ISlotRequestRepository repo;
	
	
	@Override
	public Long saveSlotRequest(SlotRequest sr) {
		// TODO Auto-generated method stub
		return repo.save(sr).getId();
	}

	@Override
	public List<SlotRequest> getAllSlotRequest() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Transactional
	public void updateSlotRequestStatus(Long id, String status) {
		// TODO Auto-generated method stub
          repo.updateSlotRequestStatus(id, status);
		
	}
	@Override
	public    List<SlotRequest>  viewSlotsByPatientMail(String patientMail) {
		// TODO Auto-generated method stub
		return repo.getAllPatientSlot(patientMail);
	}
	
	
	
	public SlotRequest getOneSlotRequest(Long id) {
		Optional<SlotRequest>opt=  repo.findById(id);
		if(opt!=null) {
			   return  opt.get();
		}
		return null;
		
	}

}
