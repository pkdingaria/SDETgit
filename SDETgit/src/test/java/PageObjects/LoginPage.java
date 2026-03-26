package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
WebDriver driver;

By txt_username = By.id("user-name");
By txt_password = By.id("password");
By Login_Button = By.id("login-button");
By logo=By.xpath("//div[@class='app_logo']");

public LoginPage(WebDriver driver) {
	this.driver=driver;
}

public void enterName(String username) {
	driver.findElement(txt_username).sendKeys(username);
}
public void enterPassword(String password) {
	driver.findElement(txt_password).sendKeys(password);
}

public void clickLoginButton() {
	driver.findElement(Login_Button).click();
}
/*public void login() {
	
}*/

public void logoDisplayed() {
	driver.findElement(logo).isDisplayed();
}

}
