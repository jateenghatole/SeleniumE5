package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashboard {

	
		@FindBy(xpath="//button[text()=' Upgrade']")
		private WebElement upgrade;
		
		@FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
		private WebElement profile;
		
		@FindBy(xpath="//a[text()='About']")
		private WebElement About;
		
		@FindBy(xpath = "//a[text()='Support']")
		private WebElement Support;
		
		@FindBy(xpath="//a[text()='Change Password']")
		private WebElement ChangePassword;
		
		@FindBy(xpath="//a[text()='Logout']")
		private WebElement Logout;

		@FindBy(xpath="//a[text()='(1) Pending Self Review']")
		private WebElement pending_self_review;

		@FindBy(xpath="//a[text()='(1) Candidate to Interview']")
		private WebElement Candidate_to_Interview;
		
		@FindBy(xpath="(//button[@type='button'])[1]")
		private WebElement Open_Close_Menu;
		
		@FindBy(xpath="(//button[@type='button'])[3]")
		private WebElement Help;
		
		@FindBy(xpath="(//button[@type='button'])[7]")
		private WebElement Assign_leave;

		@FindBy(xpath="(//button[@type='button'])[8]")
		private WebElement Leave_List;
		
		@FindBy(xpath="(//button[@type='button'])[9]")
		private WebElement Timesheets;
		
		@FindBy(xpath="(//button[@type='button'])[10]")
		private WebElement Apply_Leave;

		@FindBy(xpath="(//button[@type='button'])[11]")
		private WebElement My_Leave;
		
		@FindBy(xpath="//input[@placeholder='Search']")  //I want to use Send Keys
		private WebElement search;
		
		@FindBy(xpath="(//a[@class='oxd-main-menu-item'])[1]")
		private WebElement Admin;
		
		@FindBy(xpath="((//a[@class='oxd-main-menu-item'])[2]")
		private WebElement PIM;
		
		@FindBy(xpath="(//a[@class='oxd-main-menu-item'])[3]")
		private WebElement Leave;
		
		@FindBy(xpath="(//a[@class='oxd-main-menu-item'])[4]")
		private WebElement Time;
		
		@FindBy(xpath="(//a[@class='oxd-main-menu-item'])[5]")
		private WebElement Recruitment;

		@FindBy(xpath="(//a[@class='oxd-main-menu-item'])[6]")
		private WebElement My_Info;
		
		@FindBy(xpath="(//a[@class='oxd-main-menu-item'])[7]")
		private WebElement Performance;
		
		@FindBy(xpath="(//a[@class='oxd-main-menu-item'])[8]")
		private WebElement DashBoard;

		@FindBy(xpath="(//a[@class='oxd-main-menu-item'])[9]")
		private WebElement Directory;
		
		@FindBy(xpath="(//a[@class='oxd-main-menu-item'])[10]")
		private WebElement Maintenance;
		
		@FindBy(xpath="(//a[@class='oxd-main-menu-item'])[11]")
		private WebElement Claim;
		
		@FindBy(xpath="(//a[@class='oxd-main-menu-item'])[12]")
		private WebElement Buzz;
		
		@FindBy(xpath="//span[text()='Human Resources']")
		private WebElement Human_Resources;
		
		@FindBy(xpath="//span[text()='Engineering']")
		private WebElement Engineering;
		
		@FindBy(xpath="//span[text()='Administration']")
		private WebElement Administration;
		
		
		@FindBy(xpath="//span[text()='Client Services']")
		private WebElement Client_Services;
		
		
		@FindBy(xpath="(//span[text()='Unassigned'])[1]")
		private WebElement Unassigned;
		
		@FindBy(xpath="(//span[text()='Unassigned'])[2]")
		private WebElement Unassigned2;
		
		
		@FindBy(xpath="//span[text()='Texas R&D']")
		private WebElement Texas;
		
		
		@FindBy(xpath="//span[text()='New York Sales Office']")
		private WebElement New_York;
		
		
		

		
		
		public Dashboard(WebDriver driver)
		{
			PageFactory.initElements( driver,this);
		}
		
		public void search(String data)
		{
			search.sendKeys(data);
		}
		
		
		
		public void upgrade()
		{
			upgrade.click();
		}
		
		public void profile()
		{
			profile.click();
		}
		
		public void About ()
		{
			About.click();
		}
		
		public void Support()
		{
			Support.click();
		}
		
		public void ChangePassword()
		{
			ChangePassword.click();
		}
		
		public void Logout()
		{
			Logout.click();
		}
		
		public void pending_self_review()
		{
			pending_self_review.click();
		}
		
		public void Candidate_to_Interview()
		{
			Candidate_to_Interview.click();
		}
		
		public void Assign_leave()
		{
			Assign_leave.click();
		}
		
		public void Leave_List()
		{
			Leave_List.click();
		}
		
		public void Timesheets()
		{
			Timesheets.click();
		}
		
		public void Apply_Leave()
		{
			Apply_Leave.click();
		}
		
		public void My_Leave()
		{
			My_Leave.click();
		}
		
		public void Admin()
		{
			Admin.click();
		}
		
		public void PIM()
		{
			PIM.click();
		}
		
		public void Leave()
		{
			Leave.click();
		}
		
		public void Time()
		{
			Time.click();
		}
		
		public void Recruitment()
		{
			Recruitment.click();
		}
		
		public void Performance()
		{
			Performance.click();
		}
		
		public void My_Info()
		{
			My_Info.click();
		}
		
		public void Directory()
		{
			Directory.click();
		}
		
		public void DashBoard()
		{
			DashBoard.click();
		}
		
		public void Maintenance()
		{
			Maintenance.click();
		}
		
		public void Claim()
		{
			Claim.click();
		}
		
		public void Buzz()
		{
			Buzz.click();
		}
		
		public void Help()
		{
			Help.click();
		}
		
		public void Open_Close_Menu()
		{
			Open_Close_Menu.click();
		}
		
		public void Human_Resources()
		{
			Human_Resources.click();
		}
		
		public void Engineering()
		{
			Engineering.click();
		}
		
		public void Administration()
		{
			Administration.click();
		}
		
		public void Client_Services()
		{
			Client_Services.click();
		}
		
		public void Texas()
		{
			Texas.click();
		}
		
		public void New_York()
		{
			New_York.click();
		}
		
		public void Unassigned()
		{
			Unassigned.click();
		}
		
		public void Unassigned2()
		{
			Unassigned2.click();
		}
		
		
		
		
		
		
	}
	
