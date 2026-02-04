package Instagram;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class IGlobal {
	
		  WebDriver driver;
		  // paratimised constructor
		   public  IGlobal(String browser) 
		   {
			   switch (browser) {
			case "chrome":
				driver = new ChromeDriver();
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
			   //driver.get("https://www.amazon.in/?");
			   driver.get("https://www.instagram.com/accounts/emailsignup/?next=");
			   driver.manage().window().maximize();
		   }
	
		}


