package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leave {
	@FindBy(xpath = "//a[text()='Apply']")
 private WebElement apply;
	
	@FindBy(xpath = "//a[text()='My Leave']")
	 private WebElement myLeave;
	
	@FindBy(xpath = "//span[text()='Entitlements ']")
	 private WebElement entitlements;
	
	@FindBy(xpath = "//span[text()='Reports']")
	 private WebElement reports;
	
	@FindBy(xpath = "//span[text()='Configure']")
	 private WebElement Configure;
	
	@FindBy(xpath = "//a[text()='Leave List']")
	 private WebElement leavelist;
	
	@FindBy(xpath = "//a[text()='Assign Leave']")
	 private WebElement assignleave;
	
	@FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement fromdate;
	
	@FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[3]")
	private WebElement todate;
	
	@FindBy (xpath = "(//div[@class='oxd-select-text oxd-select-text--active'])[1]")
	private WebElement showleavewithStatus;
	
	@FindBy (xpath = "(//div[@class='oxd-select-text oxd-select-text--active'])[2]")
	private WebElement leavetype;
	
	@FindBy (xpath = "(//div[@class='oxd-select-text oxd-select-text--active'])[3]")
	private WebElement subunit;
	
	public Leave(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getApply() {
		return apply;
	}

	public WebElement getMyLeave() {
		return myLeave;
	}

	public WebElement getEntitlements() {
		return entitlements;
	}

	public WebElement getReports() {
		return reports;
	}

	public WebElement getConfigure() {
		return Configure;
	}

	public WebElement getLeavelist() {
		return leavelist;
	}

	public WebElement getAssignleave() {
		return assignleave;
	}

	public WebElement getFromdate() {
		return fromdate;
	}

	public WebElement getTodate() {
		return todate;
	}

	public WebElement getShowleavewithStatus() {
		return showleavewithStatus;
	}

	public WebElement getLeavetype() {
		return leavetype;
	}

	public WebElement getSubunit() {
		return subunit;
	}

	public void setApply() {
		apply.click();
	}

	public void setMyLeave() {
		myLeave.click();
	}

	public void setEntitlements() {
		entitlements.click();
	}

	public void setReports() {
		reports.click();
	}

	public void setConfigure() {
		Configure.click();
	}

	public void setLeavelist() {
		leavelist.click();
	}

	public void setAssignleave() {
		assignleave.click();
	}
	
	public void setFromdate(String data) {
		fromdate.sendKeys(data);;
	}

	public void setTodate(String data) {
		todate.sendKeys(data);
	}

	public void setShowleavewithStatus() {
		showleavewithStatus.click();
	}

	public void setLeavetype(WebElement leavetype) {
		this.leavetype = leavetype;
	}

	public void setSubunit(WebElement subunit) {
		this.subunit = subunit;
	}

	
	
}
