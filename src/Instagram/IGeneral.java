package Instagram;

import org.openqa.selenium.By;

public class IGeneral extends IGlobal
{
  public IGeneral() {
	  super("chrome");
  }
  // method
  public void inst() 
  {
	  // create account
	  driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div/div/div/div/div/div/div/div/div/div"
	  		+ "/div/div/div/div/div/div/div/div/div/div/div/div/div/div/div/div/div[2]/div/div/div/div/div/div/div/div[3]/div/div/div/label/div/div/div[2]/div/div/div/input")).sendKeys("prathyusha");
  // login page
	  driver.navigate().to("https://www.instagram.com/accounts/login/?hl=en");
	 // driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[3]/div/div/div/div/div/div/div/div/div[2]/form/div/div/div/div/div/div/div/label")).sendKeys("Hi");
 //driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div/div/div/div/div/div/div/div/div[3]/div/div/div/div/div/div/div/div/div[2]/form/div/div/div/div/div/div/div//label[text()='Mobile number, username or email']")).sendKeys("prathyuashu"); 
  driver.findElement(By.xpath("//input[@name='email']")).sendKeys("prathyuashu");
  // amazon 
  
  }
  
	public static void main(String[] args) {
		IGeneral inst = new IGeneral();
		inst.inst();

	}

}
