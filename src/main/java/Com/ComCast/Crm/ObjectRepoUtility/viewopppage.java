package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class viewopppage {
	
	
	@FindBy(xpath = "(//a[@data-toggle='modal'])[1]")
	private WebElement drop;
	
	@FindBy(xpath = "//button[text()='Save changes']")
	private  WebElement savechangesbutton;

	public WebElement getDrop() {
		return drop;
	}

	public WebElement getSavechangesbutton() {
		return savechangesbutton;
	}
	

}
