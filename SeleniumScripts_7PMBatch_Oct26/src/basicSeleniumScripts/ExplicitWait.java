package basicSeleniumScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) throws InterruptedException{
	
			WebDriver driver = new ChromeDriver(); // Polymorphism
			// Thread.sleep(2000); //Hold the execution 2s
			driver.manage().window().maximize();
			// Thread.sleep(2000);
			driver.get("https://www.saucedemo.com/");
			
			String ExceptedURL = "https://www.saucedemo.com/";
			String ActualURL = driver.getCurrentUrl();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			System.out.println(ExceptedURL);
			System.out.println(ActualURL);
			//Explicit Wait
				if (ExceptedURL.equals(ActualURL)) {

		WebElement username=wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("input")));			
		username.sendKeys("standard_user");	
		Thread.sleep(2000);
		WebElement password=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
		password.sendKeys("secret_sauce");
		WebElement login=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value=\"Login\"]")));
		login.click();
		
		Thread.sleep(2000);
				if(driver.getCurrentUrl().contains("inventory.html"))
				{
					System.out.println("Login Success");
				}
				
			} else {
				System.out.println("Test Case is Fail");
			}

			 driver.close();

	}

}
