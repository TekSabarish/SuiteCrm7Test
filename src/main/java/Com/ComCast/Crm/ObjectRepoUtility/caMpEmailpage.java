package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class caMpEmailpage {
	
	
	


	WebDriver driver;
	public caMpEmailpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	
	@FindBy(xpath = "//div[text()='View Campaigns']")
	private WebElement viewcamp;
	
	
	
	public WebElement getViewcamp() {
		return viewcamp;
	}



	@FindBy(xpath = "//input[@id='wiz_next_button']")
	private WebElement nextbutton;
	
	
	public WebElement getNextbutton() {
		return nextbutton;
	}

	@FindBy(xpath = "(//input[@id='name'])[1]")
    private WebElement firstname;
	
	
	@FindBy(xpath = "//select[@id='status']")
	private WebElement selectstatus;
	
	 public void selectstatus(String value) {
	        Select sel = new Select(selectstatus);
	        sel.selectByVisibleText(value);
	    }

	 public WebElement getFirstname() {
		 return firstname;
	 }

	
	 

	 public void linkEmailMarketing(String emailTemplateName) {
		// TODO Auto-generated method stub
		
	 }

	

	
	
	
	
}
