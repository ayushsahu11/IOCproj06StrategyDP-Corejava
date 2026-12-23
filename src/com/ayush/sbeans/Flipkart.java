package com.ayush.sbeans;

import java.util.Arrays;
import java.util.Random;

public final class Flipkart {
	private ICourier courier;

	public void setCourier(ICourier courier) {
		this.courier = courier;
	}
	
	public String shopping(String item[],double prices[]) {
		
		double billAmount = 0;
		
		for(double price: prices) {
			billAmount = billAmount+ price;
		}
		
		int oid = new Random().nextInt(1000);
		
		String msg = courier.deliver(oid);
		
		return Arrays.toString(item) + "item with billAmount  "+ Arrays.toString(prices)+ " bill amount "+msg;
	}
	
	
}
