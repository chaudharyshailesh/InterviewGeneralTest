package com.generaltest.ds.composit.file;

public class FileSystemDemo {

	public static void main(String[] args) {
		File file1 = new File(200, "Resume.pdf");
		File file2 = new File(500, "Picture.png");
		File file3 = new File(1200, "vaction_photo.png");
		File file4 = new File(100, "note.txt");
		
		Folder folder1 = new Folder("Document");
		folder1.addFileElement(file1);
		folder1.addFileElement(file2);
		Folder folder2 = new Folder("root");
		folder2.addFileElement(folder1);
		folder2.addFileElement(file3);
		folder2.addFileElement(file4);
		
		System.out.println("Total size of "+folder2.nameFile() +" : " +folder2.getSize());
		

	}

}
