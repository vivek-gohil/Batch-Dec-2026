package com.mindgate.main;

import java.io.File;

import com.mindgate.main.util.ReadFileUtil;

public class FileIO {
	public static void main(String[] args) {
		String path = "c:/fileio/star.txt";
		File file = new File(path);
		ReadFileUtil fileUtil = new ReadFileUtil(file);
		fileUtil.printFileContent();
	}
}
