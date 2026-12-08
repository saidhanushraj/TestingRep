package datadriventesting;

import java.util.Random;

public class GenerateRandomNumber {

	public static void main(String[] args) {
		Random random=new Random();
		
		int randomInt=random.nextInt(1000);//1000 is limit
		
		System.out.println(randomInt);

	}

}
