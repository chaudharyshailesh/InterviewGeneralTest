package com.generaltest.ds.composit.file;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemElement {
	String fileName;
	List<FileSystemElement> fileSystemElements = new ArrayList<>();

	public Folder(String fileName) {
		super();
		this.fileName = fileName;
	}

	@Override
	public int getSize() {
		int totalSize = 0;
		for(FileSystemElement fileSystemElement : fileSystemElements) {
			totalSize +=fileSystemElement.getSize();
		}
		return totalSize;
	}

	@Override
	public String nameFile() {
		
		return fileName;
	}
	
	public void addFileElement(FileSystemElement fileSystemElement) {
		
		fileSystemElements.add(fileSystemElement);
	}

}
