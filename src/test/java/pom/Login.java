package pom;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {

	//FIRST TYPE WITH  PUBLIC 
	
//	@FindBy(name="username")
//	public WebElement username;
//	
//	@FindBy(css ="input[type='password']")
//	public WebElement password;
//	
//	@FindBy(xpath = "//button[@type='submit']")
//	public WebElement login_button;
//	
//	@FindBy(xpath = "//p[text()='Forgot your password? ']")
//	public WebElement forget_button;
	
	@FindBy(name="username")
	private WebElement username;
	
	@FindBy(css ="input[type='password']")
	private WebElement password;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement login_button;
	
	@FindBy(xpath = "//p[text()='Forgot your password? ']")
	private WebElement forget_button;
	
	public Login(WebDriver driver) 
	{
		PageFactory.initElements(driver,this);
	}

	

	public void setUsername(String data) {
		assertTrue(username.isDisplayed(),"username of login is not display");
		username.sendKeys(data);
	}

	public void setPassword(String data) {
		assertTrue(password.isDisplayed(),"password of login is not display");
		password.sendKeys(data);
	}

	public void setLogin_button() {
		assertTrue(login_button.isEnabled(),"login button of login is not enable");
		login_button.click();
	}

	public void setForget_button() {
		assertTrue(login_button.isEnabled(),"forget button of login is not enable");
		forget_button.click();
	}
	
	
}
