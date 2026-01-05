package com.shopperstack.generic.utility;


import java.util.Random;

public class JavaUtility {

	public int generateRandomNum() {
		Random r = new Random();
		int random = r.nextInt(1000);
		return random;
	}
	

}
