package Com.ComCast.Crm.ObjectRepoUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class createContact {
	
	
	
	WebDriver driver;
	public createContact(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	@FindBy(xpath = "//div[text()='Create Contact']")
	private WebElement createbutton;
	
	@FindBy(xpath = "//input[@name='last_name']")
	private WebElement contactlastname;
	
	public WebElement getCreatebutton() {
		return createbutton;
	}

	public WebElement getContactlastname() {
		return contactlastname;
	}

	public WebElement getContactsavebutton() {
		return contactsavebutton;
	}


	@FindBy(xpath = "(//input[@title='Save'])[1]")
	private WebElement contactsavebutton;
	
	
	@FindBy(xpath = "//a[@class='navbar-brand with-home-icon suitepicon suitepicon-action-home']")
	private WebElement contacthome;
	
	
	@FindBy(xpath = "(//input[@id='account_name'])[1]")
    private WebElement selectaccname;
	
	
	
	
	
	public WebElement getSelectaccname() {
		return selectaccname;
	}


	@FindBy(xpath = "//button[@id='with-label']")
	private WebElement contactuser;
	
	@FindBy(xpath = "(//a[text()='Logout'])[3]")
	private WebElement contactlogout;
	
	
	
	
	
	
	
	
	
	
	public WebElement getContactlogout() {
		return contactlogout;
	}

	public WebElement getContactuser() {
		return contactuser;
	}

	
	
	public void navigateTocontactuser() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(contactuser));
	    act.moveToElement(contactuser).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(contactlogout));
	    contactlogout.click();
	}
	public WebElement getContacthome() {
		return contacthome;
		
		
		
		
		
	}
	
	

}
