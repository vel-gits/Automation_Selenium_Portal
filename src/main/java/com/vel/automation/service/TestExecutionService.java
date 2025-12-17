package com.vel.automation.service;

import org.springframework.stereotype.Service;
import java.io.*;

@Service
public class TestExecutionService {

//    public String runTest(String tag) {
//        try {
//            ProcessBuilder pb = new ProcessBuilder(
//                "cmd.exe", "/c", "mvn test -Dcucumber.filter.tags=@" + tag
//            );
//            pb.directory(new File("."));
//            pb.redirectErrorStream(true);
//
//            Process p = pb.start();
//            BufferedReader reader = new BufferedReader(
//                new InputStreamReader(p.getInputStream())
//            );
//
//            StringBuilder output = new StringBuilder();
//            String line;
//            while ((line = reader.readLine()) != null) {
//                output.append(line).append("\n");
//            }
//            return output.toString();
//        } catch (Exception e) {
//            return "ERROR: " + e.getMessage();
//        }
//    }
	
	public String runTest(String tag) {
	    try {
	        ProcessBuilder pb = new ProcessBuilder(
	                "cmd.exe", "/c",
	                "mvn test -Dcucumber.filter.tags=@" + tag
	        );

	        pb.directory(new File(
	                "C:\\Users\\velmu\\Documents\\VelmuruganR\\Work\\Automation\\Test_Scripting\\2025\\cucumber-selenium-web-FULL"
	        ));
	        pb.redirectErrorStream(true);

	        Process process = pb.start();

	        StringBuilder output = new StringBuilder();
	        try (BufferedReader reader = new BufferedReader(
	                new InputStreamReader(process.getInputStream()))) {
	            String line;
	            while ((line = reader.readLine()) != null) {
	                output.append(line).append("\n");
	            }
	        }

	        String logs = output.toString();

	        // 🔑 FINAL RESULT DECISION
	        if (logs.contains("BUILD SUCCESS")) {
	            return "PASS";
	        } else {
	            return "FAIL";
	        }

	    } catch (Exception e) {
	        return "FAIL";
	    }
	}

}
