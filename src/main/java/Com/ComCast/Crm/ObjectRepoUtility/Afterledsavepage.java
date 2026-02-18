package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Afterledsavepage {
	
	

	WebDriver driver;
	public Afterledsavepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	
	
	
	
	
	
	@FindBy(xpath = "//div[text()='View Leads']")
	private WebElement viewbutton;
	public WebElement getViewbutton() {
		return viewbutton;
	}
	
	

}
