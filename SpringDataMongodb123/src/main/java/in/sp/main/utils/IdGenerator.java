package in.sp.main.utils;

import java.util.UUID;

public class IdGenerator {
	
	public  static String generateId() {//chhose my own id not mongo db id 
		
		return UUID.randomUUID().toString().replace("-", "").substring(0, 10);// i want id 0-10 wordsof a strinf
	}

}
