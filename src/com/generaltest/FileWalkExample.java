package com.generaltest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;

public class FileWalkExample {

	public static void main(String[] args) {
		
		try(var listing = Files.walk(Path.of("/files/data").toRealPath(LinkOption.NOFOLLOW_LINKS))){
			listing.map(p -> p.getFileName().toString()).sorted((s1,s2) -> s1.length()-s2.length()).forEach(System.out::println);
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}
/**
 * file system hierarchy with in the "/files" directory:
 *     /files
 *      data
 *         qa
 *           facts.txt
 *          data.txt
 *        read.me
 */
}
