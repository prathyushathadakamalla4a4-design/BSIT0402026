package flip;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class FlGeneral extends FlGlobal {

	public FlGeneral() 
	{
		super("chrome");
		
	}
	// method
	public void Flipread () throws IOException
	{
		Properties fpro = new Properties();
		fpro.load(new FileReader(".//academy.properties"));
		// to find link
		List<WebElement> link = driver.findElements(li);
		System.out.println("academy links size:" + link.size());
		// contains first name
		String fuser = fpro.getProperty("fname");
		driver.findElement(fname).sendKeys(fuser);
		// bottom to top last name
		String luser = fpro.getProperty("lname");
		driver.findElement(lname).sendKeys(luser);
		// gender
		List<WebElement> gl = driver.findElements(radio);
		System.out.println("size of gender:" + gl.size());
		for(WebElement gl1 : gl) {
			if(gl1.getText().equalsIgnoreCase("Female")) {
				gl1.click();
				break;
			}
		}
// check box		
		WebElement checkbox = driver.findElement(By.cssSelector("#vfb-20-3"));
		
		if (checkbox.isSelected()) {
			 checkbox.click();
		} 
		String[] check = {"Selenium WebDriver", "Java", "TestNG","DevOps","Functional Testing","Others"};
		for (int i = 0; i < check.length; i++)
		{
			
			//driver.findElement(By.xpath("//*[contains(@value,'DevOps')]"));
			String xpath = "//*[contains(text(),'"+check[2]+"')]/parent::*";
		
		    driver.findElement(By.xpath(xpath)).click();
			
		}
		// street address
		String sa1 = fpro.getProperty("saddress");
		driver.findElement(sa).sendKeys(sa1);
		// building
		String build1 = fpro.getProperty("build");
		driver.findElement(By.id("vfb-13-address-2")).sendKeys(build1);
		// cuty
		String city1 = fpro.getProperty("city");
		driver.findElement(ci).sendKeys(city1);
		// with attribute contains email
		String em = fpro.getProperty("Email");
		driver.findElement(email).sendKeys(em);

	}
	public static void main(String[] args) throws IOException {
	   FlGeneral fgen = new FlGeneral();
	   fgen.Flipread();

	}

}

