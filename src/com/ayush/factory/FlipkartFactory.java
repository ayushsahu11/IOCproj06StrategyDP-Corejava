package com.ayush.factory;

import com.ayush.sbeans.BlueDart;
import com.ayush.sbeans.DTDC;
import com.ayush.sbeans.Flipkart;
import com.ayush.sbeans.ICourier;

public final class FlipkartFactory {
		public static Flipkart getInstance(String courierType) {
			
			ICourier courier = null;
			if(courierType.equalsIgnoreCase("dtdc")) {
				courier = new DTDC();
			}else if(courierType.equalsIgnoreCase("bluedart")) {
				courier = new BlueDart();
			}else {
				throw new IllegalArgumentException("Invalid courier type");
			}
			
			Flipkart fpkt = new Flipkart();
			fpkt.setCourier(courier);
			return fpkt;
		}
}
