//package StepDefinitions;
//import java.util.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.testng.Assert;
//
//import PageObjects.LoginPage;
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//
//public class PomLoginStepDefinitions {
//	WebDriver driver;	
//	LoginPage login;
//	@Given("User is on login page")
//	public void user_is_on_login_page() {
//		ChromeOptions options = new ChromeOptions();
//		options.addArguments("--password-store=basic");
//		options.addArguments("--disable-features=PasswordCheck,PasswordLeakDetection");
//		options.setExperimentalOption("prefs", Map.of(
//		    "credentials_enable_service", false,
//		    "profile.password_manager_enabled", false,
//		    "profile.password_manager_leak_detection", false
//		));
//		driver = new ChromeDriver(options);
//	    driver.get("https://www.saucedemo.com/v1/");
//	    login =new LoginPage(driver);
//		
//	}
//
//	@When("User enters valid {string} and {string}")
//	public void user_enters_valid_id_and_password(String username, String password) {
//	//    driver.findElement(By.id("user-name")).sendKeys(username);
//	   // driver.findElement(By.id("password")).sendKeys(password);
//		login.enterName(username);
//		login.enterPassword(password);
//	}
//	@And("click on login button")
//	public void click_on_login_button() {
//		   //driver.findElement(By.id("login-button")).click();
//		login.clickLoginButton();
//		}
//
//	@Then("User should be logged in and navigated to home page")
//	public void user_should_be_logged_in_and_navigated_to_home_page() {
//	    //Assert.assertTrue(driver.findElement(By.className("app_logo")).getText().equalsIgnoreCase("Swag Labs"), "Login Succesfull");
//		login.logoDisplayed();
//	}
//
//	@And("close the browser")
//	public void close_the_browser() {
//	   driver.close();
//	}
//
//
//
//}
