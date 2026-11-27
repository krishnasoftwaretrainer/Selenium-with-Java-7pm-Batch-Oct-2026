package testngscripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.*;

public class BeforeAfterGroup {

	WebDriver driver;
	WebDriverWait wait;
	
	  @BeforeGroups("smoke") 
	  public void beforeSmoke() 
	  {
	  System.out.println("Before Smoke Group"); 
	  }
	  
	  @Test(groups = { "smoke" }) 
	  public void loginTest() 
	  {
	  System.out.println("Login Test"); 
	  }
	  
	  @Test(groups = { "smoke" }) 
	  public void registrationTest() 
	  {
	  System.out.println("Registration Test"); 
	  }
	  
	  @AfterGroups("smoke") 
	  public void afterSmoke()
	  {
	  System.out.println("After Smoke Group"); 
	  }
	  
	  @BeforeGroups("regression") 
	  public void beforeRegression() 
	  {
	  System.out.println("Before Regression Group"); 
	  }
	  
	  @Test(groups = { "regression" }) 
	  public void paymentTest() 
	  {
	  System.out.println("Payment Test"); 
	  }
	  
	  @Test(groups = { "regression" }) 
	  public void logoutTest() 
	  {
	  System.out.println("Logout Test"); 
	  }
	  
	  @AfterGroups("regression") 
	  public void afterRegression() 
	  {
	  System.out.println("After Regression Group"); 
	  }
	 
	  float a=10.5f;
	
/*
	@BeforeGroups("smoke")
	public void beforeSmoke() {

		driver = new ChromeDriver();

		driver.manage().window().maximize();

		wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		driver.get("https://www.saucedemo.com/");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));

		System.out.println("Before Smoke Group - Browser Launched");
	}

	@Test(groups = { "smoke" })
	public void loginTest() {

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys("standard_user");

		driver.findElement(By.id("password")).sendKeys("secret_sauce");

		wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button"))).click();

		wait.until(ExpectedConditions.urlContains("inventory.html"));

		Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "Login Failed");

		System.out.println("Login Test Passed");
	}

	@Test(groups = { "smoke" }, dependsOnMethods = { "loginTest" })
	public void productTest() {

		String productName = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_item_name"))).getText();

		Assert.assertEquals(productName, "Sauce Labs Backpack", "Product Name Mismatch");

		System.out.println("Product Test Passed");
	}

	@AfterGroups("smoke")
	public void afterSmoke() {

		if (driver != null) {
			driver.quit();
			driver = null;
			wait = null;
		}

		System.out.println("After Smoke Group - Browser Closed");
	}

	@BeforeGroups("regression")
	public void beforeRegression() {

		driver = new ChromeDriver();

		driver.manage().window().maximize();

		wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		driver.get("https://www.saucedemo.com/");

		// Login before regression tests

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys("standard_user");

		driver.findElement(By.id("password")).sendKeys("secret_sauce");

		wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button"))).click();

		wait.until(ExpectedConditions.urlContains("inventory.html"));

		System.out.println("Before Regression Group - Login Completed");
	}

	@Test(groups = { "regression" }, dependsOnMethods = { "productTest" })
	public void addToCartTest() {

		wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack"))).click();

		String cartCount = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge"))).getText();

		Assert.assertEquals(cartCount, "1", "Cart Count Mismatch");

		System.out.println("Add To Cart Test Passed");
	}

	@Test(groups = { "regression" }, dependsOnMethods = { "addToCartTest" })
	public void checkoutTest() {

		wait.until(ExpectedConditions.elementToBeClickable(By.className("shopping_cart_link"))).click();

		wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name"))).sendKeys("Krishna");

		driver.findElement(By.id("last-name")).sendKeys("Rao");

		driver.findElement(By.id("postal-code")).sendKeys("500001");

		wait.until(ExpectedConditions.elementToBeClickable(By.id("continue"))).click();

		wait.until(ExpectedConditions.urlContains("checkout-step-two"));

		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"), "Checkout Failed");

		System.out.println("Checkout Test Passed");
	}

	@Test(groups = { "regression" }, dependsOnMethods = { "checkoutTest" })
	public void logoutTest() {

		wait.until(ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn"))).click();

		wait.until(ExpectedConditions.elementToBeClickable(By.id("logout_sidebar_link"))).click();

		// Wait until login page is displayed

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));

		Assert.assertTrue(driver.findElement(By.id("login-button")).isDisplayed(), "Logout Failed");

		System.out.println("Logout Test Passed");
	}

	@AfterGroups("regression")
	public void afterRegression() {

		if (driver != null) {
			driver.quit();
			driver = null;
			wait = null;
		}

		System.out.println("After Regression Group - Browser Closed");
	} */
}
