package utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer{
	
	
	int counter = 0;
	int retryLimit = 3;
	
	public boolean retry(ITestResult result)
	{
		if(counter< retryLimit) {
			counter++;
			return true;
		}
		return false;
	}

}


//Note way 1 : @Test(retryAnalyzer=utilities.RetryAnalyzer.class)
//way 2 : implement transform class and add listener in testng.xml