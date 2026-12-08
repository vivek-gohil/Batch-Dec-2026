package com.mindgate.main.domain;

public class Gmail implements Share {
	@Override
	public void shareItem(String location) {
		System.out.println("Sharing on Gmail");
		System.out.println("Location : " + location);
	}
}
