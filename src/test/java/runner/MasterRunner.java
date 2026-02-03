package runner;

import java.util.ArrayList;
import java.util.List;

import org.testng.TestNG;

public class MasterRunner {
	
	 public static void main(String[] args) {
	        // Step 1: Run the main test suite
	        TestNG testng = new TestNG();
	        List<String> suites = new ArrayList<>();
	        suites.add("Smoke.xml");
	        testng.setTestSuites(suites);
	        testng.run();

	        // Step 2: Re-run failed test cases
	        TestRunner.runFailedTests();
	    }
}