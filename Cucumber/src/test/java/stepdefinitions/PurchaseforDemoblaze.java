package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PurchaseforDemoblaze {
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	@Before
	  public void setup() {
	     ChromeOptions options=new ChromeOptions();
	     options.addArguments("--start-maximized");
	     driver = new ChromeDriver(options);  
	     wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
	     driver.manage().window().maximize();
	     driver.get("https://www.demoblaze.com/");
	}
	@When("user clicks on cart")
	public void user_clicks_on_cart() {
		 wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur"))).click();   
	}

	@When("user clicks on place order")
	public void user_clicks_on_place_order() {
		   wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Place Order']"))).click();
	}
	

	@When("user enters purchase details")
	public void user_enters_purchase_details() {
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys("Vithya");
		    driver.findElement(By.id("country")).sendKeys("India");
		    driver.findElement(By.id("city")).sendKeys("Salem");
		    driver.findElement(By.id("card")).sendKeys("1234567812345678");
		    driver.findElement(By.id("month")).sendKeys("May");
		    driver.findElement(By.id("year")).sendKeys("2026");
	}

	@When("user clicks purchase button")
	public void user_clicks_purchase_button() {
		 driver.findElement(By.xpath("//button[text()='Purchase']")).click();
	}

	@When("user clicks ok on confirmation")
	public void user_clicks_ok_on_confirmation() {
		 wait.until(ExpectedConditions.elementToBeClickable(
			        By.xpath("//button[text()='OK']"))).click();
	}

	@Then("user should see purchase success message")
	public void user_should_see_purchase_success_message() {

	    WebElement message = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//h2[contains(text(),'Thank you for your purchase')]"))
	    );

	    String text = message.getText();
	    System.out.println("Purchase Message: " + text);

	    Assert.assertTrue(text.contains("Thank you for your purchase"));
	}
	@After
	public void close() {
		  if (driver != null) {
		        driver.quit();
		    }
		
	}



}
