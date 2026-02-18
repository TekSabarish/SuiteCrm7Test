package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class campaignpage {
	
	
	

	WebDriver driver;
	public campaignpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	
	@FindBy(xpath = "//div[text()='Create Campaign']")
	private WebElement creatcambutton;
	
	@FindBy(xpath = "//span[@class='suitepicon suitepicon-module-emails']")
	private WebElement emailbox;
	
	
	public WebElement getEmailbox() {
		return emailbox;
	}


	public WebElement getCreatcambutton() {
		return creatcambutton;
	}


	public WebElement getCampaignName() {
		// TODO Auto-generated method stub
		return null;
	}


	public WebElement getSaveButton() {
		// TODO Auto-generated method stub
		return null;
	}


	public void linkEmailMarketing(String emailTemplateName) {
		// TODO Auto-generated method stub
		
	}


	
	

}
