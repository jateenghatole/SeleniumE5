package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {
@FindBy(xpath = "/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/input")
	private WebElement username;

@FindBy(className = "oxd-select-text-input")
private WebElement userrole;

@FindBy(xpath = "//input[@placeholder='Type for hints...']")
private WebElement 	employeeName;

@FindBy(xpath = "/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div/div[1]")
private WebElement status;

@FindBy(xpath = "//button[text()=' Search ']")
private WebElement search;

@FindBy(partialLinkText =  "oxd-button--ghost")
private WebElement Reset;

@FindBy(partialLinkText = "orangehrm-left-space")
private WebElement Submit;


public Admin(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getUsername() {
	return username;
}

public WebElement getUserrole() {
	return userrole;
}

public WebElement getEmployeeName() {
	return employeeName;
}

public WebElement getStatus() {
	return status;
}

public WebElement getSearch() {
	return search;
}

public WebElement getusername() {
	return username;
}
public WebElement getuserrole() {
	return userrole;
}
public WebElement getresetButton() {
	return Reset;
}
public WebElement getSubmitButton() {
	return Submit;
}
public void setusername(String data) {
	username.sendKeys(data);
}
/////////////////////
public void setuserrole() {
	
}
public void setEmployeename(String data) {
	employeeName.sendKeys(data);
}
public void setStatus() {
	status.click();
}
///////////////////////////
public void ClickReset() {
	Reset.click();
}
public void ClickSubmit() {
	Submit.click();
}



}
