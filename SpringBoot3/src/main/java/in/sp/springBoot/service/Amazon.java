package in.sp.springBoot.service;


import org.springframework.stereotype.Service;

@Service
public class Amazon {
	private Idelivery idelivery;
	

	public Amazon(Idelivery idelivery) {
	
		this.idelivery = idelivery;
	}

	public void setIdelivery(Idelivery idelivery) {
		this.idelivery = idelivery;
	}
	
	public Boolean deliverProduct(Double amount) {
		
		return idelivery.deliveryTheproduct(amount);
	}
	
	

}
