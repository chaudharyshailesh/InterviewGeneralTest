package com.generaltest.path;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

public class PathTest {

	public static void main(String[] args) {
		Path p1 = Paths.get("/u01/app");
		Path p2 = Paths.get("/etc/config");
        System.out.println(p1.resolve(p2));
		//p1.resolve(p2);
		// /etc/config
        Path p3 = Paths.get("bin/start.sh");
        Path p4 = Paths.get("/u01/app/bin");
        System.out.println(p1.resolve(p3));
        //p1.resolve(p2);
        // /u01/app/bin/start.sh
        //resolve() Combine paths
        System.out.println(p1.resolve("bin"));
        System.out.println(p1.resolve("/etc"));
        //relativize() Compute difference
        System.out.println(p1.relativize(p4));
        Map<String, Integer> scores;
        System.out.println(Path.of("docs", "status.txt"));
	}

}
