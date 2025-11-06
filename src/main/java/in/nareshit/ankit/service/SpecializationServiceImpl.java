package in.nareshit.ankit.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.nareshit.ankit.entity.Specialization;import in.nareshit.ankit.exception.SpecializationNotFoundException;
import in.nareshit.ankit.repo.ISpecializationRepository;

@Service
public class SpecializationServiceImpl  implements ISpecializationService{
	@Autowired
	 private ISpecializationRepository repo;
	
@Override
public void updateSpecialization(Specialization spec) {
               
	       repo.save(spec);
	
}
@Override
		public List<Specialization> getAllSpecialization() {
			            List<Specialization> list=repo.findAll();
			            return list;
		}	
	@Override
		public Specialization getOneSpecialization(Long id) {
		Specialization opt	=repo.findById(id).orElseThrow(()->new SpecializationNotFoundException("Not Found "+id));
		    return opt;
		
		/*if(opt.isPresent()) {
		   Specialization spec=	   opt.get();
		   return spec;
		}
			return null;*/
		        
		
		
		}
	
		public void removeSpecialization(Long id) {
	         repo.delete(getOneSpecialization(id));
			
		}
	@Override
		public Long saveSpecialization(Specialization spec) {
			// TODO Auto-generated method stub
			Specialization spec1=  repo.save(spec);
		return 	spec1.getId();
			
			
		}
	
	
	 @Override
	public Boolean isSpecCodeExist(String specCode) {
	                Integer count= repo.getSpecCodeCount(specCode);
	                  Boolean exist=count>0?true:false;
	                  return exist;
	      }
	 
	 @Override
	public Boolean isSpecCodeExistForEdit(String specCode, Long id) {
	
		return repo.getSpecCodeCountForEdit(specCode,id)>0;
	}
	 
	 @Override
	public Map<Long,String> getspecIdAndName() {
		
		              List<Object[]> list  =repo.getspecIdAndName();
		              
						//Map<Long, String> map = list.stream().collect(
								//Collectors.toMap(ob -> Long.valueOf(ob[0].toString()), ob -> ob[1].toString()));

		          	Map<Long,String> map=list.stream().collect(Collectors.toMap(
                            ob -> Long.valueOf(
                           		 ob[0].toString()),
                            ob -> ob[1].toString()));
		              
		              
		                 return map;
		              
		
		
	
	}
	 
}
