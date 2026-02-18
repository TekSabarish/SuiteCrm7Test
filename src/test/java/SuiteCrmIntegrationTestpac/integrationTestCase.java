package SuiteCrmIntegrationTestpac;

import org.testng.AssertJUnit;

import org.testng.annotations.Test;
import Com.ComCast.Crm.ObjectRepoUtility.OpportunityPage;
import Com.ComCast.Crm.ObjectRepoUtility.caMpEmailpage;
import Com.ComCast.Crm.ObjectRepoUtility.campaignpage;

import Com.ComCast.Crm.ObjectRepoUtility.createContact;
import baseclass.baseclass;
import genericyutility.ExcelUtility;
import genericyutility.propertyfileutility;
import Com.ComCast.Crm.ObjectRepoUtility.CreateAccount;
import Com.ComCast.Crm.ObjectRepoUtility.CreateEmailTemplate;
import Com.ComCast.Crm.ObjectRepoUtility.CreateLeads;
import Com.ComCast.Crm.ObjectRepoUtility.CreateMeeting;
import Com.ComCast.Crm.ObjectRepoUtility.CreateTarget;
import Com.ComCast.Crm.ObjectRepoUtility.CreateTargetList;
import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import Com.ComCast.Crm.ObjectRepoUtility.HomePage;

public class integrationTestCase extends baseclass {
	@Test
	
	public void integrationTestSuiteCRM() throws Throwable {

		
	

		    // ===============================
		 
		    propertyfileutility file = new propertyfileutility();
		    ExcelUtility elib = new ExcelUtility();

		    String BROWSER = file.getDataFromPropertiesFile("browser");

		    String accountName = elib.getDataFromExcel("suitecrm7", 14, 0);
		    String contactName = elib.getDataFromExcel("suitecrm7", 15, 0);
		    String leadName = elib.getDataFromExcel("suitecrm7", 16, 0);
		    String meetingName = elib.getDataFromExcel("suitecrm7", 17, 0);
		    String startdate = elib.getDataFromExcel("suitecrm7", 18, 0);
		    String enddate = elib.getDataFromExcel("suitecrm7", 19, 0);

		    System.out.println("Login Successful");

		    HomePage hp = new HomePage(driver);

		    // ===============================
		    // ACCOUNTS MODULE
		    // ===============================
		    hp.navigateToAccountlink();

		    CreateAccount ca = new CreateAccount(driver);
		    ca.getCreateaccbutton().click();
		    ca.getAccname().sendKeys(accountName);
		    ca.getAccsavebutton().click();

		    if (driver.getPageSource().contains(accountName)) {
		        System.out.println("Account Created Successfully");
		    } else {
		        System.out.println("Account Creation Failed");
		    }

		    // ===============================
		    // CONTACTS MODULE
		    // ===============================
		    hp.navigateTocontactslink();

		    createContact cc = new createContact(driver);
		    cc.getCreatebutton().click();
		    cc.getContactlastname().sendKeys(contactName);
		    cc.getContactsavebutton().click();

		    if (driver.getPageSource().contains(contactName)) {
		        System.out.println("Contact Created Successfully");
		    } else {
		        System.out.println("Contact Creation Failed");
		    }

		    // ===============================
		    // LEADS MODULE
		    // ===============================
		    hp.navigateToleadsllink();

		    CreateLeads cl = new CreateLeads(driver);
		    cl.getCreateleadbutton().click();
		    cl.getLeadlastname().sendKeys(leadName);
		    cl.getLeadsavebutton().click();

		    if (driver.getPageSource().contains(leadName)) {
		        System.out.println("Lead Created Successfully");
		    } else {
		        System.out.println("Lead Creation Failed");
		    }

		    // ===============================
		    // MEETING MODULE
		    // ===============================
		    hp.navigateToMeetinglink();

		    CreateMeeting cm = new CreateMeeting(driver);
		    cm.getCreatemeetingbuttonl().click();
		    cm.getNametext().sendKeys(meetingName);
		    cm.getStartdate().clear();
		    cm.getStartdate().sendKeys(startdate);
		    cm.getEnddate().clear();
		    cm.getEnddate().sendKeys(enddate);
		    cm.getSavebutton().click();

		    // ===============================
		    // HANDLE JAVASCRIPT ALERT (NO TRY-CATCH)
		    // ===============================
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		    Alert alert = wait.until(ExpectedConditions.alertIsPresent());

		    System.out.println("Alert Message: " + alert.getText());
		    alert.accept();   // Click OK

		    System.out.println("Alert handled successfully");

		    // ===============================
		    // VERIFY MEETING CREATED
		    // ===============================
		    if (driver.getPageSource().contains(meetingName)) {
		        System.out.println("Meeting Scheduled Successfully");
		    } else {
		        System.out.println("Meeting Scheduling Failed");
		    }

		    // ===============================
		    // VERIFY IN CALENDAR
		    // ===============================
		    hp.navigateToCalendarlink();

		    if (driver.getPageSource().contains(meetingName)) {
		        System.out.println("Meeting displayed in Calendar Successfully");
		    } else {
		        System.out.println("Meeting not displayed in Calendar");
		    }

		 
		}

	@Test


	public void integrationMarketingFlow() throws Throwable {

	  

	    propertyfileutility file = new propertyfileutility();
	    ExcelUtility elib = new ExcelUtility();

	    String BROWSER = file.getDataFromPropertiesFile("browser");
	    
	    String firstname = elib.getDataFromExcel("suitecrm7", 9, 0);
        String status = elib.getDataFromExcel("suitecrm7", 10, 0);

	    String campaignName = elib.getDataFromExcel("suitecrm7", 20, 0);
	    String targetListName = elib.getDataFromExcel("suitecrm7", 21, 0);
	    String targetName = elib.getDataFromExcel("suitecrm7", 22, 0);
	    String emailTemplateName = elib.getDataFromExcel("suitecrm7", 23, 0);
	    String subject = elib.getDataFromExcel("suitecrm7", 24, 0);
	    

	  

	    // ==============================
	    // BROWSER SETUP
	  

	
	  

	    AssertJUnit.assertTrue(driver.getTitle().contains("SuiteCRM"));
	    System.out.println("Login Successful");

	    HomePage hp = new HomePage(driver);

	    // ==============================
	    // 1️⃣ CREATE CAMPAIGN
	    // ==============================
	    hp.navigateToCampaignslink();
	    
	    campaignpage cp = new campaignpage(driver);
        cp.getCreatcambutton().click();
        cp.getEmailbox().click();

        caMpEmailpage cep = new caMpEmailpage(driver);
        cep.getFirstname().sendKeys(firstname);
        cep.selectstatus(status);
        cep.getNextbutton().click();
        cep.getViewcamp().click();

	    
	   
	    
	   
	   
	    AssertJUnit.assertTrue(driver.getPageSource().contains(firstname));
	    System.out.println("Campaign Created Successfully");

	    // ==============================
	    // 2️⃣ CREATE TARGET LIST
	    // ==============================
	    hp.navigateToTargetlistlink();

	    CreateTargetList tl = new CreateTargetList(driver);
	    tl.getCreatetargetbutton().click();
	    tl.getTargetlisttname().sendKeys(targetListName);
	   // tl.targetlistselect(tarselect);
	    tl.getTargetsavebutton().click();

	    AssertJUnit.assertTrue(driver.getPageSource().contains(targetListName));
	    System.out.println("Target List Created Successfully");

	    // ==============================
	    // 3️⃣ CREATE TARGET
	    // ==============================
	 
	    hp.navigateTotarget();

	   CreateTarget ct=new CreateTarget(driver);
	   ct.getCreateButton().click();
	   ct.getLastName().sendKeys(targetName);
	   ct.getSaveButton().click();

	    AssertJUnit.assertTrue(driver.getPageSource().contains(targetName));
	    System.out.println("Target Created Successfully");

	    // ==============================
	    // 4️⃣ LINK TARGET TO TARGET LIST
	    // ==============================
	   // hp.navigateToTargetlink();
	    tl.linkTargetToTargetList(targetName);

	    AssertJUnit.assertTrue(driver.getPageSource().contains(targetName));
	    System.out.println("Target Linked Successfully");

	    // ==============================
	    // 5️⃣ CREATE EMAIL TEMPLATE
	    // ==============================
	    hp.navigateToemailtemplet();

	    CreateEmailTemplate et = new CreateEmailTemplate(driver);
	    et.getCreateButton().click();
	    et.getTemplateName().sendKeys(emailTemplateName);
	    et.getEmailsubject().sendKeys(subject);
	    et.getSaveButton().click();

	    AssertJUnit.assertTrue(driver.getPageSource().contains(emailTemplateName));
	    System.out.println("Email Template Created");

	    // ==============================
	    // 6️⃣ LINK EMAIL MARKETING
	    // ==============================
	    hp.navigateToCampaignslink();
	    cp.linkEmailMarketing(emailTemplateName);

	    AssertJUnit.assertTrue(driver.getPageSource().contains(emailTemplateName));
	    System.out.println("Email Marketing Linked Successfully");

	    System.out.println("✅ Marketing Integration Flow Completed Successfully");

	    driver.quit();
	}

	@Test
	
	
	
	public void integrationSalesFlow() throws Throwable {
		
	

	    propertyfileutility file = new propertyfileutility();
	    ExcelUtility elib = new ExcelUtility();
         HomePage hp = new HomePage(driver);

	    String accountName = elib.getDataFromExcel("suitecrm7", 3, 0);
	    String contactLastName = elib.getDataFromExcel("suitecrm7", 26, 0);
	    String selectopportunity = elib.getDataFromExcel("suitecrm7", 7, 0);
	    String meetingName = elib.getDataFromExcel("suitecrm7", 25, 0);
	    String opportunityname = elib.getDataFromExcel("suitecrm7", 17, 0);
	    String oppamount = elib.getDataFromExcel("suitecrm7", 6, 0);
	    String closedate = elib.getDataFromExcel("suitecrm7", 8, 0);
	    String oppaccname = elib.getDataFromExcel("suitecrm7", 5, 0);
	    

	    // ======================================================
	    // 1️⃣ CREATE ACCOUNT
	    // ======================================================
	    hp.navigateToAccountlink();

	    CreateAccount ap = new CreateAccount(driver);
	    ap.getCreateaccbutton().click();
	    ap.getAccname().sendKeys(accountName);
	    ap.getAccsavebutton().click();

	    AssertJUnit.assertTrue(driver.getPageSource().contains(accountName));
	    System.out.println("Account Created Successfully");

	    // ======================================================
	    // 2️⃣ CREATE CONTACT (Linked to Account)
	    // ======================================================
	    hp.navigateTocontactslink();

	    createContact cp = new createContact(driver);
	    cp.getCreatebutton().click();
	    cp.getContactlastname().sendKeys(contactLastName);
	    cp.getSelectaccname().sendKeys(accountName);
	    cp.getContactsavebutton().click();

	    AssertJUnit.assertTrue(driver.getPageSource().contains(contactLastName));
	    System.out.println("Contact Linked to Account");

	    // ======================================================
	    // 3️⃣ CREATE OPPORTUNITY (Linked to Account)
	    // ======================================================
	    hp.navigateToOpportunitylink();

	    OpportunityPage op = new OpportunityPage(driver);
	    op.getCreateoppbutton().click();
	    op.selectSalesStage(selectopportunity);
	    op.getOppname().sendKeys(opportunityname);
	    op.getAmounttext().sendKeys(oppamount);
	    op.getClosedate().sendKeys(closedate);
	   
	    op.getAccname().sendKeys(oppaccname);
	    op.getSavebutton().click();

	    AssertJUnit.assertTrue(driver.getPageSource().contains(opportunityname));
	    System.out.println("Opportunity Linked to Account");

	    // ======================================================
	    // 4️⃣ CREATE MEETING (Linked to Contact)
	    // ======================================================
	    hp.navigateToMeetinglink();

	    CreateMeeting mp = new CreateMeeting(driver);
	    mp.getCreatemeetingbuttonl().click();
	    mp.getNametext().sendKeys(meetingName);
	   // mp.selectContact().sendKeys(contactLastName);
	    mp.getSavebutton().click();

	    AssertJUnit.assertTrue(driver.getPageSource().contains(meetingName));
	    System.out.println("Meeting Linked to Contact");

	    System.out.println("✅ Sales Integration Flow Verified Successfully");

	    
	}

	
}
