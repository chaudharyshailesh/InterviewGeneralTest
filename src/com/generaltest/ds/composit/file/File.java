package com.generaltest.ds.composit.file;

public class File implements FileSystemElement {
	private int size;;
	private String fileName;

	public File(int size, String fileName) {
		super();
		this.size = size;
		this.fileName = fileName;
	}

	@Override
	public int getSize() {
		
		return size;
	}

	@Override
	public String nameFile() {
		
		return fileName;
	}
	

}
