package amazonlcart;

import org.openqa.selenium.By;

public class AGeneral extends AGlobal
{
	
	// default constructor to call constructor from another class(AGlobal)
	public AGeneral() {
		super("chrome");
	}
	// method
 public void mamaz() throws InterruptedException {
	// driver.findElement(By.xpath("/html/body/div/header/div/div[6]/div[2]/div/div/ul/li[8]/div/a")).click();
	 driver.findElement(H).click();
	 // Particular
	 driver.findElement(particular).click();
	 // amazon
	 driver.navigate().to("https://www.amazon.in/");
	 //Thread.sleep(5000);
	 // search
	 driver.findElement(By.xpath("//input[@placeholder='Search Amazon.in']")).sendKeys("Mobile");
	 }

	public static void main(String[] args) throws InterruptedException 
	{
       AGeneral gen = new AGeneral();
      gen.mamaz();

	}

}
