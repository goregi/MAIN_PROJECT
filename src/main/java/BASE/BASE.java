package BASE;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class BASE {
	
	
	protected  WebDriver driver;
	
	protected ExtentHtmlReporter report;
	protected ExtentTest test;
	protected ExtentReports extent;
	String url ="https://jpetstore.aspectran.com/account/newAccountForm";
	
	@BeforeTest
	
	public void setup() {
		
		
		report = new ExtentHtmlReporter("./REPORT/project_report.html");
		report.config().setDocumentTitle("Main Project");
		report.config().setReportName("Functional Testing of JPetStore Demo Site");
		report.config().setTheme(Theme.DARK);
		
		extent= new ExtentReports();
		extent.attachReporter(report);
	
		extent.setSystemInfo("Hostname", "Local Host");
		extent.setSystemInfo("OS", "Windows");
		extent.setSystemInfo("Testername", "Gopika Regi");
		extent.setSystemInfo("Browser", "Chrome");
		
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
				
	}
	
	@AfterMethod	
	public void Browserclose(ITestResult result) {
		
		
		if(result.getStatus()==ITestResult.FAILURE) {
			
			test.log(Status.FAIL, "Test case Failed" +" " + result.getName());
			test.log(Status.FAIL, "Test case Failed" +" " + result.getThrowable());
		}
		
		else if(result.getStatus()==ITestResult.SKIP) {
			
			test.log(Status.SKIP, "Test case skipped" +" " + result.getName());
			test.log(Status.SKIP, "Test case skipped" +" " + result.getThrowable());
		}
		
		else if (result.getStatus()==ITestResult.SUCCESS) {
			
			
			test.log(Status.PASS, "Test case Passed" +" " + result.getName());
			
		}
	}
	
	@AfterTest
	
	public void quit() {
		
		extent.flush();
		driver.quit();
	}

}
