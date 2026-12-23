package com.ayush.sbeans;

public class BlueDart implements ICourier{

	@Override
	public String deliver(int oid) {
		return oid +" orderid item kept for delivery by BlueDart";
	}
	
}
