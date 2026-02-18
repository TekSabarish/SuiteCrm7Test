package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateTargetList {
	
	
	WebDriver driver;
	public CreateTargetList(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	@FindBy(xpath = "(//div[@class='actionmenulink'])[1]")
	private WebElement createtargetbutton;
	
	
	@FindBy(xpath = "//input[@name='name']")
	private WebElement targetlistname;
	
	@FindBy(xpath = "//select[@name='list_type']")
	private WebElement targetlistselect;
	
	
	 public void targetlistselect(String value) {
	        Select sel = new Select(targetlistselect);
	        sel.selectByVisibleText(value);
	    }
	

	@FindBy (xpath = "(//input[@class='button primary'])[1]")
	private WebElement targetlistsavebutton;





	public WebElement createBtn;
	public WebElement getCreatetargetbutton() {
		return createtargetbutton;
	}


	public WebElement getTargetlisttname() {
		return targetlistname;
	}


	public WebElement getTargetsavebutton() {
		return targetlistsavebutton;
	}


	public void linkTargetToTargetList(String targetName) {
		// TODO Auto-generated method stub
		
	}

}
