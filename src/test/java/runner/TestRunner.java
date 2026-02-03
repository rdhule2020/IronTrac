package runner;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.TestNG;

public class TestRunner {
	
	 public static void runFailedTests() {
	        String failedTestPath = "test-output/testng-failed.xml"; // Relative path

	        File file = new File(failedTestPath);
	        if (file.exists()) {
	            System.out.println("Found failed test suite. Re-running failed test cases...");

	            List<String> suiteFiles = new ArrayList<>();
	            suiteFiles.add(failedTestPath);

	            TestNG testng = new TestNG();
	            testng.setTestSuites(suiteFiles);
	            testng.run();

	        } else {
	            System.out.println("No failed test suite found at: " + failedTestPath);
	        }
	    }

	    public static void main(String[] args) {
	        runFailedTests();
	    }
}