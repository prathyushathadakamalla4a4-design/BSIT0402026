package famazon;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


public class FAGeneral  extends FAGlobal
{

	public FAGeneral() {
		super("chrome");
		
	}
	// method to fetch data from amazon properties
	public void  readamazondata() throws IOException, InterruptedException 
	{
		// fileinputstream :-
		//The FileInputStream class in Java is used to read data from a file in the form of bytes. It’s ideal for reading binary data such as images or audio files.
		// filereader :-
		//FileReader is designed exclusively for reading character-based data (plain text) and automatically uses the platform's default character encoding for conversion. 
	Properties amazon =  new Properties();
    amazon.load(new FileReader(".//Amazon.properties"));
    String user = amazon.getProperty("username");
    driver.findElement(By.id("ap_email")).sendKeys(user);
    System.out.println( "username:" + amazon.get("username")); 
    // continue button
    driver.findElement(By.id("continue")).click();
    Thread.sleep(3000);
    String pass = amazon.getProperty("password");
    driver.findElement(By.id("ap_password")).sendKeys(pass);
    System.out.println( " password" + amazon.get("password")); 
    // sign in button
    driver.findElement(By.id("auth-signin-button")).click();
    
    String[] a = {"Female", "Male"};
    
    for (int i = 0; i < a.length; i++) {
    	String d ="//*[contains(text(),'"+a[i]+"')]/parent::*";
	}
    
    
  
     
	}
	
	  public void f1() {
	    List<WebElement> l1=	driver.findElements(By.tagName("input"));

	  l1.get(0).sendKeys("ddd");
	  }
	

	public static void main(String[] args) throws IOException, InterruptedException
	{
		FAGeneral am = new FAGeneral();
		am.readamazondata();

	}

}
