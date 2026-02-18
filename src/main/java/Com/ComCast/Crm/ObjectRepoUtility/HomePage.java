package Com.ComCast.Crm.ObjectRepoUtility;

import java.security.PrivateKey;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	
	@FindBy (xpath = "(//a[@class='dropdown-toggle grouptab'])[1]")
	private WebElement salesnavi;
	
	
	@FindBy (xpath = "(//a[text()='Marketing'])[1]")
	private WebElement marketnavi;
	
	@FindBy (linkText = "Support")
	private WebElement supportnavi;
	
	@FindBy(xpath = "(//a[@class='dropdown-toggle grouptab'])[4]")
	private WebElement Activitynavi;
	
	@FindBy(xpath = "//a[text()='Collaboration']")
	private WebElement collabortionnavi;
	
	@FindBy(xpath = "//a[@id='grouptab_5']")
	private WebElement Allnavi;
	
	@FindBy(xpath = "(//span[@class='suitepicon suitepicon-action-current-user'])[2]")
	private WebElement userlink;
	
	@FindBy(xpath = "(//a[@data-toggle='dropdown'])[3]")
	private WebElement createlink;
	
	
	
	public WebElement getCreatelink() {
		return createlink;
	}

	public WebElement getUserlink() {
		return userlink;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getSalesnavi() {
		return salesnavi;
	}

	public WebElement getMarketnavi() {
		return marketnavi;
	}

	public WebElement getSupportnavi() {
		return supportnavi;
	}

	public WebElement getCollabortionnavi() {
		return collabortionnavi;
	}

	public WebElement getAllnavi() {
		return Allnavi;
	}
	
	
	@FindBy(xpath = "//a[text()='Email - Templates']")
	private WebElement emailtemplet;
	
	
	@FindBy(xpath = "(//a[text()='Create Accounts'])[3]")
	private WebElement Accountlink;
	
	
	@FindBy(xpath = "(//a[text()='Create Contacts'])[3]")
	private WebElement contactslink;
	
	@FindBy(xpath = "(//a[text()='Opportunities'])[1]")
	private WebElement Opportunitylink;
	
	@FindBy(xpath = "(//a[text()='Leads'])[1]")
	private WebElement leadsllink;
	
	@FindBy(xpath = "(//a[text()='Campaigns'])[1]")
	private WebElement Campaignslink;
	
	@FindBy(xpath = "//a[@id='moduleTab_6_Targets - Lists']")
	private WebElement Targetlislink;

	
	@FindBy(xpath = "(//a[text()='Cases'])[1]")
	private WebElement Caseslink;
	
	@FindBy(xpath = "(//a[text()='Calendar'])[1]")
	private WebElement Calendarlink;
	
	@FindBy(xpath = "(//a[text()='Calls'])[1]")
	private WebElement Callslink;
	
	
	@FindBy(xpath = "//a[@id='moduleTab_6_Meetings']")
	private WebElement Meetinglink;
	
	
	@FindBy (xpath = "(//a[@id='moduleTab_6_Emails'])[1]")
	private WebElement emaillink;
	
	
	@FindBy (xpath = "(//a[text()='Tasks'])[1]")
	private WebElement Tasklink;
	
	@FindBy(xpath = "(//a[text()='Notes'])[1]")
	private WebElement Noteslink;
	
	@FindBy(xpath = "(//a[text()='Documents'])[1]")
	private WebElement Documentlink;
	
	@FindBy(xpath = "//a[@id='moduleTab_6_Projects']")
	private WebElement projectlink;
	
	@FindBy(xpath = "(//a[text()='Quotes'])[1]")
	private WebElement quoteslink;
	
	@FindBy(xpath = "(//a[text()='Employees'])[3]")
	private WebElement Employesslink;
	
	@FindBy(xpath = "//a[@id='moduleTab_6_Targets']")
	private WebElement target;
	
	public WebElement getTarget() {
		return target;
	}

	public WebElement getEmployesslink() {
		return Employesslink;
	}


	@FindBy(xpath = "(//a[text()='Logout'])[3]")
	private WebElement logoutlink;
	
	
	

	public WebElement getLogoutlink() {
		return logoutlink;
	}

	public WebElement getQuoteslink() {
		return quoteslink;
	}

	public WebElement getProjectlink() {
		return projectlink;
	}

	public WebElement getDocumentlink() {
		return Documentlink;
	}

	public WebElement getNoteslink() {
		return Noteslink;
	}

	public WebElement getCalendarlink() {
		return Calendarlink;
	}

	public WebElement getCallslink() {
		return Callslink;
	}

	public WebElement getMeetinglink() {
		return Meetinglink;
	}

	public WebElement getEmaillink() {
		return emaillink;
	}

	public WebElement getTasklink() {
		return Tasklink;
	}

	public WebElement getCaseslink() {
		return Caseslink;
	}

	public WebElement getTargetlink() {
		return Targetlislink;
	}

	public WebElement getCampaignslink() {
		return Campaignslink;
	}

	public WebElement getLeadsllink() {
		return leadsllink;
	}

	public WebElement getOpportunity() {
		return Opportunitylink;
	}

	public WebElement getContactslink() {
		return contactslink;
	}

	public WebElement getAccountlink() {
		return Accountlink;
	}
	
	
	
	
	
	public void navigateToemailtemplet() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(Allnavi));
	    act.moveToElement(Allnavi).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(emailtemplet));
	    emailtemplet.click();
	}
	
	public void navigateToAccountlink() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(createlink));
	    act.moveToElement(createlink).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(Accountlink));
	    Accountlink.click();
	}
	
	public void navigateTotarget() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(marketnavi));
	    act.moveToElement(marketnavi).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(target));
	    target.click();
	}
	
	
	public void navigateTocontactslink() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(createlink));
	    act.moveToElement(createlink).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(contactslink));
	    contactslink.click();
	}

       
	
	public void navigateToOpportunitylink() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(salesnavi));
	    act.moveToElement(salesnavi).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(Opportunitylink));
	    Opportunitylink.click();
	}
	
	
	public void navigateToMeetinglink() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(Activitynavi));
	    act.moveToElement(Activitynavi).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(Meetinglink));
	    Meetinglink.click();
	}
 
 
  
  
 
  public void navigateToleadsllink(){
		
		Actions act=new Actions(driver);
		act.moveToElement(salesnavi).perform();		
		leadsllink.click();
		
		
	}
  
  
  public void navigateToCampaignslink() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(marketnavi));
	    act.moveToElement(marketnavi).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(Campaignslink));
	    Campaignslink.click();
	}

  
  public void navigateToTargetlistlink() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(marketnavi));
	    act.moveToElement(marketnavi).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(Targetlislink));
	    Targetlislink.click();
	}


  public void navigateToCaseslink(){
		
		Actions act=new Actions(driver);
		act.moveToElement(supportnavi).perform();		
      Caseslink.click();
		
		
	}
  
  public void navigateToTasklink(){
		
		Actions act=new Actions(driver);
		act.moveToElement(Activitynavi).perform();		
    Tasklink.click();
		
		
	}
  
 
  
  public void navigateToemaillink() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(Activitynavi));
	    act.moveToElement(Activitynavi).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(emaillink));
	    emaillink.click();
	}
  

		
		
	
  
  public void navigateToCallslink() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(Activitynavi));
	    act.moveToElement(Activitynavi).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(Callslink));
	    Callslink.click();
	}
  
 
  public void navigateToCalendarlink() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(Activitynavi));
	    act.moveToElement(Activitynavi).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(Calendarlink));
	    Calendarlink.click();
	}
  
 
  
  public void navigateToNoteslink(){
		
		Actions act=new Actions(driver);
		act.moveToElement(Activitynavi).perform();		
        Noteslink.click();
		
		
	}
  
  public void navigateToDocumentlink(){
		
		Actions act=new Actions(driver);
		act.moveToElement(collabortionnavi).perform();		
      Documentlink.click();
		
		
	}
  
  public void navigateToprojectlink() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(collabortionnavi));
	    act.moveToElement(collabortionnavi).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(projectlink));
	    projectlink.click();
	}

  public void navigateToquoteslink(){
		
		Actions act=new Actions(driver);
		act.moveToElement(Allnavi).perform();		
  quoteslink.click();
		
		
	}
  
  
  
  
  public void navigateTologoutlink() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(userlink));
	    act.moveToElement(userlink).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(logoutlink));
	    logoutlink.click();
	}
  
  
  public void navigateToEmployesslink() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions act = new Actions(driver);

	    wait.until(ExpectedConditions.visibilityOf(userlink));
	    act.moveToElement(userlink).perform();

	    wait.until(ExpectedConditions.elementToBeClickable(Employesslink));
	    Employesslink.click();
	}

  
  public void signout() {

	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        wait.until(ExpectedConditions.visibilityOf(userlink));

	        Actions act = new Actions(driver);
	        act.moveToElement(userlink).perform();

	        wait.until(ExpectedConditions.elementToBeClickable(logoutlink));
	        logoutlink.click();

	    } catch (Exception e) {
	        System.out.println("Logout skipped - already logged out or session closed");
	    }
	}

  
 


	
	
	}
  

	


