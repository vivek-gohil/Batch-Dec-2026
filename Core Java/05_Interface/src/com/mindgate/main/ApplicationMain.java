package com.mindgate.main;

import java.util.Scanner;

import com.mindgate.main.app.Application;
import com.mindgate.main.domain.Gmail;
import com.mindgate.main.domain.OneDrive;
import com.mindgate.main.domain.SMS;
import com.mindgate.main.domain.Share;
import com.mindgate.main.domain.WhatsApp;

public class ApplicationMain {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Application application = null;
		Share share = null;
		int choice;
		String location;
		System.out.println("Menu");
		System.out.println("1. WhatsApp");
		System.out.println("2. OneDrive");
		System.out.println("3. Gmail");
		System.out.println("4. SMS");
		System.out.println("Please select app to share :");
		choice = scanner.nextInt();
		switch (choice) {
		case 1:
			share = new WhatsApp();
			break;
		case 2:
			share = new OneDrive();
			break;
		case 3:
			share = new Gmail();
			break;
		case 4:
			share = new SMS();
			break;
		default:
			System.out.println("Invalid Choice");
			break;
		}
		if (choice > 0 && choice <= 4) {
			application = new Application(share);
			System.out.println("Enter location: ");
			scanner.nextLine();
			location = scanner.nextLine();
			application.shareToApplication(location);
		}
	}
}
