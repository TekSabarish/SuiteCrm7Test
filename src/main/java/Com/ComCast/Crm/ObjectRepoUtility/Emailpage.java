package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Emailpage {
	
	
	
	WebDriver driver;
	public Emailpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	
	@FindBy(xpath = "(//div[@class='actionmenulink'])[1]")
	private WebElement emailbutton;
	
	
	
	@FindBy(xpath = "//input[@name='emails_email_templates_name']")
	private WebElement emailtemplet;
	
	@FindBy(xpath = "//iframe[@class='tox-edit-area__iframe']")
	private WebElement emailtextarea;
	
	
	
	
	public WebElement getEmailbutton() {
		return emailbutton;
	}
	
	

}
