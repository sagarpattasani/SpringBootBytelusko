package in.sp.springBoot.service;

import org.springframework.stereotype.Service;

@Service
public class Fedex implements Idelivery {

	public Fedex () {
		System.out.println("fedex bean created");
	}

	@Override
	public Boolean deliveryTheproduct(Double amount) {
		System.out.println("deliver by Fedex "+amount);
		return true;
		
	}
}
