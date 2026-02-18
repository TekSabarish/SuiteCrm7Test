package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class OpportunityPage {
	
	WebDriver driver;
	public OpportunityPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	@FindBy(xpath = "//div[text()='View Opportunities']")
	private WebElement viewopp;
	
	public WebElement getViewopp() {
		return viewopp;
	}

	@FindBy (name = "name")
	private WebElement oppname;
	
	
	@FindBy(xpath = "(//input[@id='account_name'])[1]")
	private WebElement accname;
	
	
	
	@FindBy(name = "date_closed")
	private WebElement closedate;
	
	
	@FindBy (name="amount")
	private WebElement amounttext;
	
	
	@FindBy (name="sales_stage")
	private WebElement salesstage;
	
	
	@FindBy(xpath = "(//div[text()='Create Opportunity'])[1]")
	private WebElement createoppbutton;
	
	
	public WebElement getCreateoppbutton() {
		return createoppbutton;
	}


	@FindBy(xpath = "(//input[@class='button primary'])[2]")
	private WebElement savebutton;
	public WebElement getOppname() {
		return oppname;
	}


	public WebElement getAccname() {
		return accname;
	}


	public WebElement getClosedate() {
		return closedate;
	}


	public WebElement getAmounttext() {
		return amounttext;
	}

	 public void selectSalesStage(String value) {
	        Select sel = new Select(salesstage);
	        sel.selectByVisibleText(value);
	    }


	public WebElement getSavebutton() {
		return savebutton;
	}

}
