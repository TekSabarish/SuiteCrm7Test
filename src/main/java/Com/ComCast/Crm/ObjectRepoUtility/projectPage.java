package Com.ComCast.Crm.ObjectRepoUtility;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class projectPage {
	
	
	
	
	WebDriver driver;
	public projectPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	   @FindBy(xpath = "//div[text()='Create Project']")
	   private WebElement createprojectbutton;
	   
	    
	   public WebElement getCreateprojectbutton() {
		   return createprojectbutton;
	   }
	   
	   
	   
	   @FindBy(name = "name")
	   private 	WebElement fname;
	   public WebElement getFname() {
		   return fname;
	   }
	   
	   @FindBy(name = "estimated_start_date")
	    private WebElement startDateIcon;

	    // End Date Calendar Icon
	    @FindBy(name = "estimated_end_date")
	    private WebElement endDateIcon;

	    
	    @FindBy(name="override_business_hours")
	    private WebElement checkbox;
	    
	    
	    @FindBy(name = "search_first_name")
	    private WebElement searchfirstname;
	    
	    @FindBy(xpath = "(//input[@title='Save'])[2]")
	    private WebElement savebutton;
	    
	    
	    
	    
	    public WebElement getSavebutton() {
			return savebutton;
		}


		@FindBy(name="search_last_name")
	    private WebElement searchlastname;
	    
	    
	    @FindBy(xpath = "(//input[@class='button'])[2]")
	    private WebElement searchbutton;
		public WebElement getStartDateIcon() {
			return startDateIcon;
		}


		public WebElement getEndDateIcon() {
			return endDateIcon;
		}


		public WebElement getSearchfirstname() {
			return searchfirstname;
		}


		public WebElement getSearchlastname() {
			return searchlastname;
		}


		public WebElement getSearchbutton() {
			return searchbutton;
		}
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	   
	    }


