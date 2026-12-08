package com.mindgate.main.domain;

public class OneDrive implements Share {
	@Override
	public void shareItem(String location) {
		System.out.println("Sharing on OneDrive");
		System.out.println("Location : " + location);
	}
}
