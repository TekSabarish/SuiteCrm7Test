package Com.ComCast.Crm.ObjectRepoUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateAccount {
	
	
	WebDriver driver;
	public CreateAccount(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	public WebElement getCreateaccbutton() {
		return createaccbutton;
		
	}
	
	public WebElement getViewaccbutton() {
		return viewaccbutton;
	}
	
	public WebElement getImportaccbutton() {
		return importaccbutton;
	}
	

	public WebElement getAccname() {
		return Accname;
	}

	@FindBy (xpath = "//a[@data-action-name='Create']")
	private WebElement createaccbutton;
	
	@FindBy(xpath = "//a[@data-action-name='List']")
	private WebElement viewaccbutton;
	
	
	@FindBy(xpath = "//a[@data-action-name='Import']")
	private WebElement importaccbutton;
	
	@FindBy(xpath = "//input[@name='name']")
	private WebElement Accname;
	
	@FindBy(xpath = "(//input[@title='Save'])[1]")
	private WebElement Accsavebutton;
	
	
	
	public WebElement getAccsavebutton() {
		return Accsavebutton;
	}
	
	
	public void clickSave() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(Accsavebutton));
	    Accsavebutton.click();
	}

	public void createAccount(String accountName) {
		// TODO Auto-generated method stub
		
	}

	
	
	
	
	
	
	
	

}
