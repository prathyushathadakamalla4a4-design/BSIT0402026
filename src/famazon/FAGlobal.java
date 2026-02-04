package famazon;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class FAGlobal
{
	 WebDriver driver;
	  // paratimised constructor
	   public  FAGlobal(String browser) 
	   {
		   switch (browser) {
		case "chrome":
			driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			System.out.println("Launching chrome browser");
			break;
		case "firefox":
			driver = new FirefoxDriver();
			System.out.println("Launching Firefox browser");
			break;
		case "Explorer":
			driver = new InternetExplorerDriver();
			System.out.println("Launching Explorer browser");
			break;
		
		default:
			System.out.println("please enter correct name of browser" + browser);
			
		}
		   driver.get("https://spcentral.amazon.in/");
		   //driver.get("http://ebay.com/");
		   driver.manage().window().maximize();
}
}
