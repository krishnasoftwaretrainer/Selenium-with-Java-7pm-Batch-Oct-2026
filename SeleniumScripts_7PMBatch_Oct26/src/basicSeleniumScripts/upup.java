package basicSeleniumScripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class upup 
{
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=22636");
		JavascriptExecutor js =  (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,900)");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//p[text()=\"  I have work experience (excluding internships)\"]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()=\"Upload Resume\"]")).click();
		//Thread.sleep(2000);
		Runtime.getRuntime().exec("D:\\Selenium\\naukari.exe");


	}

}
