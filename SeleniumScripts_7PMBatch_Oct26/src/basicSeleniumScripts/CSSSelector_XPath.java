package basicSeleniumScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelector_XPath {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver(); //
		driver.manage().window().maximize();
		 //Thread.sleep(2000);
		driver.get("https://www.saucedemo.com/");
		
		//By using ID
		//driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		//By using ClassName
		//driver.findElement(By.cssSelector(".input_error.form_input")).sendKeys("standard_user");
		//By using TagName
		//driver.findElement(By.cssSelector("input")).sendKeys("standard_user");
		//By using Attribute
		//driver.findElement(By.cssSelector("input[placeholder=\"Username\"]")).sendKeys("standard");
		//By using Attribute with contains
		//driver.findElement(By.cssSelector("input[placeholder*=\"Userna\"]")).sendKeys("standard");
		//By using Attribute with startsWith
		//driver.findElement(By.cssSelector("input[placeholder^=\"sername\"]")).sendKeys("fsdfsi");
		//By using Attribute with endsWith
		//driver.findElement(By.cssSelector("input[placeholder$=\"sername\"]")).sendKeys("fsdfsi");

		//Xpath
	
	
	}

}
