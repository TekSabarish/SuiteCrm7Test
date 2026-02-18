package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Afteraccsavepage {
	
	WebDriver driver;
	public Afteraccsavepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}

	
	
	
	
	
	
	@FindBy(xpath = "//a[@class='navbar-brand with-home-icon suitepicon suitepicon-action-home']")
	private WebElement homeicon;

	public WebElement getHomeicon() {
		return homeicon;
	}
}
