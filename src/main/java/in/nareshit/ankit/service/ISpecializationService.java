package in.nareshit.ankit.service;

import java.util.List;
import java.util.Map;

import in.nareshit.ankit.entity.Specialization;

public interface ISpecializationService {
    public  Long saveSpecialization(Specialization spec);
    public List<Specialization> getAllSpecialization();
    public void removeSpecialization(Long id);
    public Specialization getOneSpecialization(Long id);
    public void updateSpecialization(Specialization spec);
    
    public Boolean isSpecCodeExist(String specCode);
    
    public Boolean isSpecCodeExistForEdit(String specCode,Long id);
    
    
    public Map<Long,String> getspecIdAndName();
    
    	
	
}
