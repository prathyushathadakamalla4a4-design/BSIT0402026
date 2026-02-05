import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.openqa.selenium.ie.InternetExplorerDriver;

public class Base extends Locator
{
WebDriver driver;
//pra


// constructor :- default constructor because browser we can select default we can resuable browsers

// default constructor
public Base(String browser) {
	// switch case :- which ever we want browser we have to select that by using super constructor in main class 
	// to execute that particular test case in browser

	switch (browser) {
	case "chrome": 
	
		driver = new ChromeDriver();
		System.out.println("All test cases are executing in chrome browser");
	   break;
	
	case "firefox": 
	
		driver = new FirefoxDriver();
		System.out.println("All test cases are executing in  Firefox browser");
	break;
	
	case "Explorer": 
	
		driver = new InternetExplorerDriver();
		System.out.println("All test cases are executing in  Explorer browser");
		break;
	
	case "Edge": 
	
		driver = new EdgeDriver();
		System.out.println("All test cases are executing in  Edge browser");
		break;
	
	default:
		throw new IllegalArgumentException("No sunch browser. please check once " + browser);
	}
	

driver.get("https://www.flipkart.com/");	
driver.manage().window().maximize();

}
}

