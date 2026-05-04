package stepdefinitions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CategoryforDemoblaze {
	
	WebDriver driver;
	WebDriverWait wait;
	@Before
	  public void setup() {
	     ChromeOptions options=new ChromeOptions();
	     options.addArguments("--start-maximized");
	     driver = new ChromeDriver(options);  
	     wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
	     driver.manage().window().maximize();
	     driver.get("https://www.demoblaze.com/");
	}
	     
	 
	@When("the user selects laptop category for cart")
	    public void the_user_click_the_laptops_in_the_home_page() {
	        driver.findElement(By.linkText("Laptops")).click();
	    }

	@Then("the user should see list of laptop products")
	public void the_user_should_see_list_of_laptop_products() {
		 List<WebElement> products = driver.findElements(By.xpath("//div[@class='card h-100']"));
	      Assert.assertTrue(products.size() > 0);
	      System.out.println("Laptop products displayed: " + products.size());
	}

	@When("the user click the Phones in the home page")
	public void the_user_click_the_phones_in_the_home_page() {
		 driver.findElement(By.linkText("Phones")).click();
	}

	@Then("the user should see list of phone products")
	public void the_user_should_see_list_of_phone_products() {
		  List<WebElement> products = driver.findElements(By.xpath("//div[@class='card h-100']"));
	        Assert.assertTrue(products.size() > 0);
	        System.out.println("Phone products displayed: " + products.size());
	}

	@When("the user click the Monitors in the home page")
	public void the_user_click_the_monitors_in_the_home_page() {
		driver.findElement(By.linkText("Monitors")).click();
	}

	@Then("the user should see list of monitor products")
	public void the_user_should_see_list_of_monitor_products() {
		List<WebElement> products = driver.findElements(By.xpath("//div[@class='card h-100']"));
        Assert.assertTrue(products.size() > 0);
        System.out.println("Monitor products displayed: " + products.size());
	}
	
	@After
	public void close() {
		  if (driver != null) {
		        driver.quit();
		    }
	}



}
