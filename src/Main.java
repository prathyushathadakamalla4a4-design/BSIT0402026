

public class Main extends Base
{
// constructor
	public Main() {
		super("chrome");
		
	}
	// method1 class name is Locator
	public void search() {
		driver.findElement(sl).sendKeys("laptop"); // Books realme 16 pro
		driver.findElement(sl).submit();
		
	}
	// method2  class name is Product
	public void pc()
	{
	try {
		driver.findElement(pro2).click();
		Thread.sleep(3000);
	}
	catch (Exception e) {
		System.out.println("please check once name assigned varaiable of product");
	}
	}
	

	public static void main(String[] args) 
	{
     		// creating object by using class name
		Main st = new Main();
		st.search();
		
		st.pc();

	}
}
