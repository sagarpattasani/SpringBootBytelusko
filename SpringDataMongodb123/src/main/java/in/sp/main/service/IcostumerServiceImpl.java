package in.sp.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.dto.CostumerDto;
import in.sp.main.model.Costumer;
import in.sp.main.repo.IcostumerRepo;
@Service
public class IcostumerServiceImpl implements IcostumerService {
	
	@Autowired
	private IcostumerRepo repo;

	@Override
	public String registerCustomer(CostumerDto dto) {
		
		Costumer cx= new Costumer();
		BeanUtils.copyProperties(dto, cx);
		
		Costumer cxDoc=repo.save(cx);
		
	
		return "costumer info stored in with id"+cxDoc.getId();
	}

	@Override
	public List<Costumer> findAllCustomers() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public String removeDocument(String id) {

		Optional<Costumer> optinal=repo.findById(id);
		
		
		if(optinal.isPresent() ) {
			
			
			repo.deleteById(id);
		return "costumer id will be deleted "+id;
		}
		return "costumer id will be not  deleted "+id; 
	}

}
