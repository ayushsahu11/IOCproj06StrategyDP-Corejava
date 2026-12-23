package com.ayush.main;

import com.ayush.factory.FlipkartFactory;
import com.ayush.sbeans.Flipkart;

public class StrategyTest {
	public static void main(String[] args) {
		Flipkart  fpkt = FlipkartFactory.getInstance("dtdc");
		
		String msg = fpkt.shopping(new String[] {"Shirt","pant","tshirt","Shoes"},new double[] {1500,2000,1000,4500});
		System.out.println(msg);
	}
}
