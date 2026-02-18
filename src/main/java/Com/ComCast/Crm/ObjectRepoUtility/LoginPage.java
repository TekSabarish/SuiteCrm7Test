package Com.ComCast.Crm.ObjectRepoUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage   {
	
	
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}


	  

	    @FindBy(name = "user_name")
	    private WebElement usernameEdt;

	    
	  //input[@name='username_password'
	    @FindBy(xpath = "//input[@name='username_password']")
	    private WebElement passwordEdt;

	    @FindBy(xpath = "//input[@id='bigbutton']")
	    private WebElement loginBtn;

	 

	    public void logintoapp(String username, String password) {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(usernameEdt));

	        usernameEdt.sendKeys(username);
	        passwordEdt.sendKeys(password);
	        loginBtn.click();
	    }



		

	
	


}












