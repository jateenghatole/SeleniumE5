package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	@FindBy(name="username")
	private WebElement username;
	
	@FindBy(xpath = "//input[@name='password']")
	private WebElement password;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement login_button;
	
	@FindBy(xpath = "//p[text()=\"Forgot your password? \"]")
	private WebElement forget_button;

	

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		}



	public WebElement getUsername() {
		return username;
	}



	public WebElement getPassword() {
		return password;
	}



	public WebElement getLogin_button() {
		return login_button;
	}



	public WebElement getForget_button() {
		return forget_button;
	}



	public void setUsername(String data) {
		username.sendKeys(data);
	}



	public void setPassword(String data) {
		password.sendKeys(data);
	}



	public void setLogin_button() {
		login_button.click();
	}



	public void setForget_button() {
		forget_button.click();
	}

	
	
}
