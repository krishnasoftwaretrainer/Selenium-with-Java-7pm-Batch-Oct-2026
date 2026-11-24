package basicSeleniumScripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoItScript {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=22636");
	
		JavascriptExecutor js =  (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,400)", "");
		Thread.sleep(2000);
		WebElement status=driver.findElement(By.xpath("//p[normalize-space()='I have work experience (excluding internships)']"));
		status.click();
		Thread.sleep(2000);
		
		WebElement UploadResume=driver.findElement(By.xpath("//button[normalize-space()='Upload Resume']"));
		UploadResume.click();
		Thread.sleep(2000);
		Runtime.getRuntime().exec("D:\\Selenium\\autoitscript.exe");
		
		//Thread.sleep(2000);
		//Register now
	

	}

}
