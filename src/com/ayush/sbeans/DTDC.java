package com.ayush.sbeans;

public class DTDC implements ICourier{

	@Override
	public String deliver(int oid) {
		return oid +" orderid item kept for delivery by DTDC";
	}
	
}
