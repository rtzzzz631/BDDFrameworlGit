package StepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepsDefinition {
	//intializing driver
	static WebDriver driver;

@Given("user is on login page")
public void user_is_on_login_page() {
	// Write code here that turns the phrase above into concrete actions
    
	
	driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://www.saucedemo.com/");
	
    
}


@When("user enters valid username and password {string} {string}")
//public void user_eneters_valid_username_and_password() {

  public void user_enters_valid_username_and_password(String username, String password ) {
  driver.findElement(By.id("user-name")).sendKeys(username);
  driver.findElement(By.id("password")).sendKeys(password);
  
}

@And("click on login button")
public void click_on_login_button() {
    // Write code here that turns the phrase above into concrete actions
driver.findElement(By.id("login-button")).click();
}

@Then("user is navigated to homepage")
public void user_is_navigated_to_homepage() {
    // Write code here that turns the phrase above into concrete actions
Assert.assertTrue(driver.findElements(By.xpath("//div[text()='Swag Labs']")).size()>0,"user is navigated to homepage");
	
	
}

//@And("close the browser")
//public void close_the_browser() {
//    // Write code here that turns the phrase above into concrete actions
//   driver.close();
//}


}
