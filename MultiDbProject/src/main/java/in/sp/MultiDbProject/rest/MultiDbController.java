package in.sp.MultiDbProject.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import in.sp.MultiDbProject.model.costumer.Costumer;
import in.sp.MultiDbProject.model.product.Product;
import in.sp.MultiDbProject.repo.cx.IcostumeRepo;
import in.sp.MultiDbProject.repo.pd.IproductRepo;

@RestController
public class MultiDbController {
	
@Autowired
	private IcostumeRepo repo1;
@Autowired
	private IproductRepo repo2;
@GetMapping("/getallcx")
public List<Costumer>  getAllCx(){
	
	return repo1.findAll();
}

@GetMapping("/getallpd")	
public List<Product> getAllPd(){
	
	return  repo2.findAll();
}

	

}
