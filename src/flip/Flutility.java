package flip;

import org.openqa.selenium.By;

public class Flutility
{
  // total web site links 
	By li = By.tagName("a");
	// first name
	By fname = By.xpath("//*[contains(@name,'vfb-5')]");
	// last name
	By lname = By.xpath("//*[contains(@name,'vfb-7')]");
	// radio button
	By radio = By.xpath("//*[contains(@type,'radio')]/following-sibling::*");
	//street address
	By sa = By.xpath("/html/body/div[2]/div[2]/div[2]/div/div/section/div/div/div/div/div/div/div/form/fieldset/ul/li[5]/div/span[2]/input");
	// city
	By ci = By.xpath("//input[@name='vfb-13[city]']");
	// email
	By email = By.xpath("//input[contains(@class,'vfb-text vfb-medium required email valid')]");
}
