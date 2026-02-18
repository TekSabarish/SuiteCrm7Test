package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateLeads {
	
	

	
	WebDriver driver;
	public CreateLeads(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	@FindBy(xpath = "//div[text()='Create Lead']")
	private WebElement createleadbutton;
	
	@FindBy(xpath = "//input[@name='last_name']")
	private WebElement leadlastname;
	
	@FindBy(xpath = "(//input[@title='Save'])[1]")
	private WebElement leadsavebutton;
	public WebElement getCreateleadbutton() {
		return createleadbutton;
	}

	public WebElement getLeadlastname() {
		return leadlastname;
	}

	public WebElement getLeadsavebutton() {
		return leadsavebutton;
	}
	
	
	

}
