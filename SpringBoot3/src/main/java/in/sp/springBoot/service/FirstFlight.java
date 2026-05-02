package in.sp.springBoot.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class FirstFlight implements Idelivery {
	
	
	public FirstFlight() {
		System.out.println("First flight bean created");
	}

	@Override
	public Boolean deliveryTheproduct(Double amount) {
		System.out.println("deliver by first flight"+amount);
		return true;
		
	}


	

}
