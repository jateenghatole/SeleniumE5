package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pim {

	@FindBy(xpath = "/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/div/div/input")
	private WebElement employeeName;
	
	@FindBy(xpath = "/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/input")
	private WebElement employeeId;
	
	@FindBy(xpath = "//div[text()='Current Employees Only']")
	private WebElement employeeStatus;
	
	@FindBy(xpath = "/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[5]/div/div[2]/div/div/input")
	private WebElement supervisorName;
	
	@FindBy(xpath = "/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[6]/div/div[2]/div/div/div[1]")
	private WebElement jobTitle;
	
	@FindBy(xpath = "/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[7]/div/div[2]/div/div/div[1]")
	private WebElement subUnit;
	
	@FindBy(xpath="/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]")
	private WebElement serach;
	
	
	public Pim(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}


	public WebElement getEmployeeName() {
		return employeeName;
	}


	public WebElement getEmployeeId() {
		return employeeId;
	}


	public WebElement getEmployeeStatus() {
		return employeeStatus;
	}


	public WebElement getSupervisorName() {
		return supervisorName;
	}


	public WebElement getJobTitle() {
		return jobTitle;
	}


	public WebElement getSubUnit() {
		return subUnit;
	}


	public WebElement getSerach() {
		return serach;
	}


	
	
	//////////////////////////////
	
	public void setEmployeeName(String data) {
		employeeName.sendKeys(data);
	}


	public void setEmployeeId(String id) {
		employeeId.sendKeys(id);
	}


	public void setEmployeeStatus() {
		employeeStatus.click();
	}


	public void setSupervisorName(String data) {
		supervisorName.sendKeys(data);
	}


	public void setJobTitle() {
		jobTitle.click();
	}


	public void setSubUnit() {
		subUnit.click();
	}


	public void setSerach() {
		serach.click();
	}
	
	
}
