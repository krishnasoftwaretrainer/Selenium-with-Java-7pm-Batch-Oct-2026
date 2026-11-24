package basicSeleniumScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ImpliciWaits {

	public static void main(String[] args) throws InterruptedException{
	
			WebDriver driver = new ChromeDriver(); // Polymorphism
			// Thread.sleep(2000); //Hold the execution 2s
			driver.manage().window().maximize();
			// Thread.sleep(2000);
			driver.get("https://www.saucedemo.com/");
			
			String ExceptedURL = "https://www.saucedemo.com/";
			String ActualURL = driver.getCurrentUrl();

			System.out.println(ExceptedURL);
			System.out.println(ActualURL);
			//Implicit Wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			if (ExceptedURL.equals(ActualURL)) {

				// driver.findElement(By.id("user-name")).sendKeys("standard_user");
				driver.findElement(By.tagName("input")).sendKeys("standard_user");
				Thread.sleep(2000);
				driver.findElement(By.name("password")).sendKeys("secret_sauce");
				// driver.findElement(By.tagName("input")).sendKeys("secret_sauce");
				Thread.sleep(2000);
				// driver.findElement(By.className("submit-button btn_action")).click();
				// driver.findElement(By.xpath("/html/body/div/div/div[2]/div[1]/div/div/form/input")).click();
				driver.findElement(By.xpath("//input[@value=\"Login\"]")).click();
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
