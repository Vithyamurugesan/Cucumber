package stepdefinitions;

import java.time.Duration;
import org.testng.Assert;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Cartfordemoblaze {
	
	WebDriver driver;
	WebDriverWait wait;
	@Before
	  public void setup() {
	     ChromeOptions options=new ChromeOptions();
	     options.addArguments("--start-maximized");
	     driver = new ChromeDriver(options);  
	     wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
	     driver.get("https://www.demoblaze.com/");
	}
	     
	@Given("user is logged into Demoblaze")
	public void user_is_logged_into_demoblaze() {

	    wait.until(ExpectedConditions.elementToBeClickable(By.id("login2"))).click();

	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")))
	        .sendKeys("vithyamurugesan");

	    driver.findElement(By.id("loginpassword")).sendKeys("1234");
	    driver.findElement(By.xpath("//button[text()='Log in']")).click();
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("logInModal")));
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
	    System.out.println("Login successful");
	}
	@Given("the user click the Laptops in the home page")
	public void the_user_click_the_laptops_in_the_home_page() {
	    WebElement laptops = wait.until( ExpectedConditions.elementToBeClickable(By.linkText("Laptops")));
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", laptops);
	}


	
	@When("user click {string}")
	public void user_click(String category) {

	    WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(category)));
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", product);
	    System.out.println("Found Product: " + product.getText());
	}

	@When("click add to cart")
	public void click_add_to_cart() {
		 wait.until(ExpectedConditions.elementToBeClickable(By.linkText("MacBook air"))).click();
		 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add to cart']"))).click();
		 wait.until(ExpectedConditions.alertIsPresent());
		 driver.switchTo().alert().accept();
		 System.out.println("Alert handled successfully.");
		 driver.findElement(By.id("cartur")).click();

		
	    
	}

	@Then("the user can see the message the product added and click ok and can see product that is added to cart by clicking the cart link")
	public void the_user_can_see_the_message_the_product_added_and_click_ok_and_can_see_product_that_is_added_to_cart_by_clicking_the_cart_link() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Products']")));
	    System.out.println("Navigated to cart page successfully.");
	
	}

	@Then("check the MacBook air is added to cart")
	public void check_the_mac_book_air_is_added_to_cart() {
		  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//tbody/tr")));
		    WebElement product = driver.findElement(By.xpath("//tbody/tr/td[2]"));
		    String actualProduct = product.getText();
		    System.out.println("Product in cart: " + actualProduct);
		    Assert.assertEquals(actualProduct, "MacBook air");
	}
	
	@After
	public void close() {
		  if (driver != null) {
		        driver.quit();
		    }
		
	}


}
