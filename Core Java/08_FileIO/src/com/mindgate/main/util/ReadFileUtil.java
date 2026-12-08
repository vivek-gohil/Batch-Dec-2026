package com.mindgate.main.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

public class ReadFileUtil {
	private Reader reader;

	public ReadFileUtil(File file) {
		try {
			reader = new FileReader(file);
		} catch (FileNotFoundException e) {
			System.out.println("Invalid File Path");
			System.out.println(e.getMessage());
		}
	}

	public void printFileContent() {
		if (reader != null) {
			try {
				int c = reader.read();
				while (c != -1) {
					char cr = (char) c;
					System.out.print(cr);
					if (cr == ' ') {
						System.out.println();
					}
					c = reader.read();
				}
			} catch (IOException e) {
				System.out.println("Exception while reading file");
			} finally {
				try {
					reader.close();
					reader = null;
				} catch (IOException e) {
					System.out.println("Exception while closing reader");
				}
			}
		}
	}

}
