package com.mindgate.main.domain;

public class SMS implements Share {
	@Override
	public void shareItem(String location) {
		System.out.println("Sharing on SMS");
		System.out.println("Location : " + location);

	}
}
