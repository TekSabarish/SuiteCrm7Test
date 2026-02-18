package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class viewleadpage {
	WebDriver driver;
	public viewleadpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	
	
	@FindBy(xpath = "(//label[@class='glyphicon bootstrap-checkbox initialized-checkbox glyphicon-check'])[1]")
	private WebElement selectlead;

	public WebElement getSelectlead() {
		return selectlead;
	}

}
