//package StepDefinitions;
//package StepDefinitions;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import pageObject.loginPage;
//public class POMLoginStepDefinitions {
//	
//	
//		//intializing driver
//		 WebDriver driver;
//		loginPage login;
//		
//
//	@Given("user is on login page")
//	public void user_is_on_login_page() {
//	    
//		driver = new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		driver.get("https://www.saucedemo.com/");
//		
//	    
//	}
//
//
//	
//	@When("user enters valid username and password {string} {string}")
//	  public void user_enters_valid_username_and_password(String username, String password ) {
//	 // driver.findElement(By.id("user-name")).sendKeys(username);
//	  //driver.findElement(By.id("password")).sendKeys(password);
//		login = new loginPage(driver);
//		login.enterUsername(username);
//		login.enterPassword(password);
//	  
//	}
//
//	@And("click on login button")
//	public void click_on_login_button() {
//	   login.clickLogin();
//	}
//
//	@Then("user is navigated to homepage")
//	public void user_is_navigated_to_homepage() {
//	    
//		login.isAppLogoDisplayed();
//	//Assert.assertTrue(driver.findElements(By.xpath("//div[text()='Swag Labs']")).size()>0,"user is navigated to homepage");
//		
//		
//	}
//
//	@And("close the browser")
//	public void close_the_browser() {
//	    
//    driver.close();
//    }
//
//
//	}
//
//
