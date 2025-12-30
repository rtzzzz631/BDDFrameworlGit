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
import pageFactory.homePageFactory;
import pageFactory.loginPageFactory;

public class PageFactoryLoginStepsDefinition {

		WebDriver driver;
		loginPageFactory login;
		homePageFactory home;

	@Given("user is on login page")
	public void user_is_on_login_page() {
		// Write code here that turns the phrase above into concrete actions
	    
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.saucedemo.com/");
		
	    
	}


	@When("user enters valid username and password {string} {string}")

	  public void user_enters_valid_username_and_password(String username, String password ) {
//	 
		login = new loginPageFactory(driver);
		login.enterUsername(username);
		login.enterPassword(password);
	  
	}

	@And("click on login button")
	public void click_on_login_button() {
      
		login.clickOnLoginButton();

	}

	@Then("user is navigated to homepage")
	public void user_is_navigated_to_homepage() {
	    
		home = new homePageFactory(driver);
		home.isCartDisplayed();
	//Assert.assertTrue(driver.findElements(By.xpath("//div[text()='Swag Labs']")).size()>0,"user is navigated to homepage");
		
		
	}

	//@And("close the browser")
	//public void close_the_browser() {
//	    // Write code here that turns the phrase above into concrete actions
	//   driver.close();
	//}
}

	


