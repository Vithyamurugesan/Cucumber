package stepdefinitions;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginforDemoblaze {
	WebDriver driver;
	WebDriverWait wait;
	@Before
	  public void setup() {
	     ChromeOptions options=new ChromeOptions();
	     options.addArguments("--start-maximized");
	     driver = new ChromeDriver(options);  
	     wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
	     driver.manage().window().maximize();
	}
	     

    @Given("User is on the Home page of Demoblaze")
    public void user_is_on_the_home_page_of_demoblaze() {
        driver.get("https://www.demoblaze.com/");
    }

    @Given("user clicks the login link")
    public void user_clicks_the_login_link() {
    	   driver.findElement(By.id("login2")).click();
    }

    @When("user enters username as {string}")
    public void user_enters_username_as(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")))
            .sendKeys(username);
    }

    @When("user enters password as {string}")
    public void user_enters_password_as(String password) {
        driver.findElement(By.id("loginpassword")).sendKeys(password);
    }

    @When("user click login button")
    public void user_click_login_button() {
        driver.findElement(By.xpath("//button[text()='Log in']")).click();
    }

    @Then("user should be logged in successfully and user can see the welcome username")
    public void user_should_be_logged_in_successfully_and_user_can_see_the_welcome_username() {
        WebElement welcome = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
        Assert.assertTrue(welcome.isDisplayed());
        System.out.println("Login Successful: " + welcome.getText());
        driver.findElement(By.id("logout2")).click();
    }
    
    @When("user enters invalid username as {string}")
    public void user_enters_invalid_username_as(String username) {
    	WebElement name=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
    	name.sendKeys(username);
    }

    @When("user enters invalid password as {string}")
    public void user_enters_invalid_password_as(String password) {
    	 driver.findElement(By.id("loginpassword")).sendKeys(password);
    }

    @Then("the user should see an alert {string}")
    public void the_user_should_see_an_alert(String expectedMessage) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());  
        String actualMessage = alert.getText();
        System.out.println("Alert Message: " + actualMessage);
        Assert.assertTrue(actualMessage.contains(expectedMessage));
        alert.accept();
    }


    @After
    public void close() {
    	  if (driver != null) {
    	        driver.quit();
    	    }
    }
}  