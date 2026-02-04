package qaplay;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;

public class QaGlobal 
{
	 WebDriver driver;
	
	  // paratimized constructor
	  public QaGlobal(String browser) {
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
			   driver.get("https://qaplayground.dev/");
			   driver.manage().window().maximize();
			 
			 

		}
}
