package com.mindgate.main.domain;

public class WhatsApp implements Share {
	@Override
	public void shareItem(String location) {
		System.out.println("Sharing On WhatsApp");
		System.out.println("Location : " + location);
	}
}
