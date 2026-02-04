package qaplay;


import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class QaGeneral  extends QaGlobal{

	public QaGeneral() {
		super("chrome");
		
		
	}
	public void qa1() {
		driver.findElement(By.xpath("//h3[text()='Verify Your Account']")).click();
		// particular
		driver.findElement(By.xpath("//input[@class='code']/following-sibling::*")).sendKeys("9");
		//driver.findElement(By.xpath("//input[@class='code']/parent::*")).sendKeys("9");
		driver.navigate().back();
		
	}
	public void tag() {
		driver.findElement(By.xpath("//*[contains(text(),'Tags Input Box')]")).click();
		// remove all
		driver.findElement(By.xpath("/html/body/main/div/div[3]/button")).click();
		// text writing
	 WebElement text =	driver.findElement(By.xpath("/html/body/main/div/div[2]/ul/input"));
	 text.sendKeys("Javascript");
	 text.click();
	 // navigation back
	 driver.navigate().back();
	}
	public void drop() {
		driver.findElement(By.xpath("//*[contains(text(),'#react')]/parent::*")).click();
		
		driver.findElement(By.xpath("//li[@class='nav-item']/following-sibling::*/following-sibling::*/following-sibling::*")).click();
		//settings
		driver.findElement(By.xpath("//a[@class='menu-item']/following-sibling::*")).click();
		// html
		driver.findElement(By.xpath("//a[text()='HTML']")).click();
	}
	//tab
	public void tab() {
		driver.navigate().to("https://qaplayground.dev/apps/new-tab/");
		//link
         String parentWindow = driver.getWindowHandle();
		driver.findElement(By.cssSelector("#open")).click();
		//all window
		Set<String> allWindows = driver.getWindowHandles();
		//for child window
		for (String window : allWindows)  {
			if (!window.equals(parentWindow)) {
				driver.switchTo().window(window);
			}
		}
	     driver.close();
		//back to main tab
		driver.switchTo().window(parentWindow);
		//driver.quit(); 
		}
	 
	//pop-up window
	public void pop() {
		/*driver.get("https://qaplayground.dev/apps/popup/");
		// open app button
		driver.findElement(By.id("login")).click();
		HashMap< String, Integer> contentsettings = new HashMap<String, Integer>();
		HashMap<String, Object> profile = new HashMap<String, Object>();
		HashMap<String, Object> pref = new HashMap<String, Object>();
		contentsettings.put("notifications", 2);
		profile.put("managed-default-content-settings", contentsettings);
		pref.put("profile", profile);
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", pref); */
		driver.get("https://qaplayground.dev/apps/popup/");
		   //parent window
		 String parentWindow = driver.getWindowHandle();
		   //open button
		driver.findElement(By.xpath("//a[text()='Open']")).click();
		   //all window handles
		Set<String> allWindows = driver.getWindowHandles();
		    // child window
		for (String window : allWindows)   {
			if (!window.equals(parentWindow))  {
				driver.switchTo().window(window);
			}
		}
		     //submit
		driver.findElement(By.xpath("//button[@type='button']")).click();
		//driver.close();
			// again parent window
		driver.switchTo().window(parentWindow);
		
	
		
	}
	// context menu
	public void cm() throws InterruptedException {
		driver.navigate().to("https://qaplayground.dev/apps/context-menu/");
		  Actions  qa = new Actions(driver);
		qa.moveToElement(driver.findElement(By.xpath("/html/body/main/div/p"))).contextClick().build().perform();
		Thread.sleep(2000);
		driver.navigate().to("https://qaplayground.dev/apps/mouse-hover/");
		qa.moveToElement(driver.findElement(By.xpath("//div[@class='poster-container']"))).build().perform();
	}
	
public void qc() {
		driver.quit();
	}

	public static void main(String[] args) throws InterruptedException 
	{
		QaGeneral gen = new QaGeneral();
		gen.qa1();
		gen.tag();
		gen.drop();
		gen.tab();
		gen.pop();
		gen.cm();
		//gen.qc();
		

	}

}
 