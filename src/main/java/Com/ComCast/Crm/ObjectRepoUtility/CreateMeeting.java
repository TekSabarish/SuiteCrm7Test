package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import lombok.experimental.FieldDefaults;

public class CreateMeeting {
	
	WebDriver driver;
	public CreateMeeting(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	@FindBy (xpath = "//div[text()='Schedule Meeting']")
	private WebElement createmeetingbuttonl;
	
	
	@FindBy(xpath = "//input[@name='name']")
	private WebElement nametext;
	
	
	@FindBy(xpath = "//input[@id='date_start_date']")
	private WebElement startdate;
	
	
	@FindBy (xpath = "//input[@id='date_end_date']")
	private WebElement enddate;
	
	
	@FindBy(xpath = "(//input[@id='SAVE_HEADER'])[1]")
	private WebElement savebutton;
	public WebElement getNametext() {
		return nametext;
	}


	public WebElement getStartdate() {
		return startdate;
	}


	public WebElement getEnddate() {
		return enddate;
	}


	public WebElement getSavebutton() {
		return savebutton;
	}


	public WebElement getCreatemeetingbuttonl() {
		return createmeetingbuttonl;
	}
	
	
	
	     
	

}
