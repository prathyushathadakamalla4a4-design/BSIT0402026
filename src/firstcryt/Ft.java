package firstcryt;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Ft 
{
 WebDriver driver;
 @BeforeClass
 public void launch()
 {
	 driver = new ChromeDriver();
	 driver.get("https://www.firstcry.com");
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 driver.manage().window().maximize();
 }
 @Test
 public void search() {
	WebElement s =  driver.findElement(By.id("search_box"));
	s.clear();
	s.sendKeys("books");
	//button
	driver.findElement(By.xpath("//span[@class='search-button']")).click();
	//driver.findElement(By.xpath("//div[@class='list_img wifi']/following-sibling::*")).click();
	driver.findElement(By.linkText("Babyhug Pocket Board Books- Set of 10| Back to Back 22...")).click();
	// direct because above is highleting but not clicking
	//driver.navigate().to("https://www.firstcry.com/babyhug/babyhug-pocket-board-books-set-of-10-back-to-back-22-pages-basic-concepts-early-learning-pocket-sized-pre-school-book-premium-quality-and-handy-ideal-for-gifting/8138198/product-detail");
	 // add to cart
	WebElement  ad = driver.findElement(By.xpath("//span[text()='ADD TO CART']/parent::*"));
	 JavascriptExecutor js = (JavascriptExecutor)driver;
	 js.executeScript("arguments[0].click();", ad); 
	 
 }
 
}
