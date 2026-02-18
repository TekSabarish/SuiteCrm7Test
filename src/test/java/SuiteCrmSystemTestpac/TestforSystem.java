package SuiteCrmSystemTestpac;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import Com.ComCast.Crm.ObjectRepoUtility.Afteraccsavepage;
import Com.ComCast.Crm.ObjectRepoUtility.CreateAccount;
import Com.ComCast.Crm.ObjectRepoUtility.CreateLeads;
import Com.ComCast.Crm.ObjectRepoUtility.HomePage;

import Com.ComCast.Crm.ObjectRepoUtility.OpportunityPage;
import Com.ComCast.Crm.ObjectRepoUtility.caMpEmailpage;
import Com.ComCast.Crm.ObjectRepoUtility.campaignpage;
import Com.ComCast.Crm.ObjectRepoUtility.createContact;
import Com.ComCast.Crm.ObjectRepoUtility.projectPage;
import baseclass.baseclass;
import genericyutility.ExcelUtility;
import genericyutility.propertyfileutility;
import org.testng.Assert;

public class TestforSystem extends baseclass {

    @Test
    public void createcontactandaccTest() throws Throwable {

        ExcelUtility elib = new ExcelUtility();

        String accuntname = elib.getDataFromExcel("suitecrm7", 1, 0);
        String contactname = elib.getDataFromExcel("suitecrm7", 1, 1);

        // Login already done in BaseClass

        HomePage hp = new HomePage(driver);
        hp.navigateToAccountlink();

        CreateAccount ca = new CreateAccount(driver);
        ca.getCreateaccbutton().click();
        ca.getAccname().sendKeys(accuntname);
        ca.getAccsavebutton().click();

        AssertJUnit.assertTrue(driver.getPageSource().contains(accuntname));
        System.out.println("Account Created Successfully - VERIFIED");

        Afteraccsavepage asp = new Afteraccsavepage(driver);
        asp.getHomeicon().click();

        hp.navigateTocontactslink();

        createContact cc = new createContact(driver);
        cc.getCreatebutton().click();
        cc.getContactlastname().sendKeys(contactname);
        cc.getContactsavebutton().click();

        AssertJUnit.assertTrue(driver.getPageSource().contains(contactname));
        System.out.println("Contact Created Successfully - VERIFIED");
        
        cc.navigateTocontactuser();
    }

	
	@Test
	public void createLeadandOppTest() throws Throwable {

	    propertyfileutility file = new propertyfileutility();
	    ExcelUtility elib = new ExcelUtility();

	    String leadname = elib.getDataFromExcel("suitecrm7", 2, 0);
	    String accountname = elib.getDataFromExcel("suitecrm7", 3, 0);
	    String oppname = elib.getDataFromExcel("suitecrm7", 4, 0);
	    String oppaccname = elib.getDataFromExcel("suitecrm7", 5, 0);
	    String oppaccamount = elib.getDataFromExcel("suitecrm7", 6, 0);
	    
	    String startdate = elib.getDataFromExcel("suitecrm7", 12, 0);
	     String enddate = elib.getDataFromExcel("suitecrm7", 13, 0);

	

	    HomePage hp = new HomePage(driver);
	    hp.navigateToleadsllink();

	    CreateLeads cl = new CreateLeads(driver);
	    cl.getCreateleadbutton().click();
	    cl.getLeadlastname().sendKeys(leadname);
	    cl.getLeadsavebutton().click();

	    // ✅ VERIFY LEAD
	    Assert.assertTrue(driver.getPageSource().contains(leadname));
	    System.out.println("Lead Created Successfully - VERIFIED");

	    hp.navigateToAccountlink();
	    CreateAccount ca = new CreateAccount(driver);
	    ca.getCreateaccbutton().click();
	    ca.getAccname().sendKeys(accountname);
	    ca.getAccsavebutton().click();

	    Assert.assertTrue(driver.getPageSource().contains(accountname));
	    System.out.println("Account Created Successfully - VERIFIED");

	    hp.navigateToOpportunitylink();

	    OpportunityPage op = new OpportunityPage(driver);
	    op.getCreateoppbutton().click();
	    op.getAccname().sendKeys(accountname);
	    op.getAmounttext().sendKeys(oppaccamount);
	    op.getClosedate().sendKeys(enddate);
	    op.getOppname().sendKeys(oppname);
	    op.getSavebutton().click();

	    // ✅ VERIFY OPPORTUNITY
	    Assert.assertTrue(driver.getPageSource().contains(oppname));
	    System.out.println("Opportunity Created Successfully - VERIFIED");

	    driver.quit();
	}
	
	
	@Test
	public void createsampleTest1() throws Throwable {

	    propertyfileutility file = new propertyfileutility();
	    ExcelUtility elib = new ExcelUtility();

	    String firstname = elib.getDataFromExcel("suitecrm7", 9, 0);
	    String fname = elib.getDataFromExcel("suitecrm7", 11, 0);
	    String startdate = elib.getDataFromExcel("suitecrm7", 12, 0);
	     String enddate = elib.getDataFromExcel("suitecrm7", 13, 0);


	    
	    HomePage hp = new HomePage(driver);
	    hp.navigateToCampaignslink();

	    campaignpage cp = new campaignpage(driver);
	    cp.getCreatcambutton().click();
	    cp.getEmailbox().click();

	    caMpEmailpage cep = new caMpEmailpage(driver);
	    cep.getFirstname().sendKeys(firstname);
	    cep.getNextbutton().click();

	    // ✅ VERIFY CAMPAIGN
	    Assert.assertTrue(driver.getPageSource().contains(firstname));
	    System.out.println("Campaign Created Successfully - VERIFIED");

	    hp.navigateToprojectlink();

	    projectPage pp = new projectPage(driver);
	    pp.getCreateprojectbutton().click();
	    pp.getFname().sendKeys(fname);
	    pp.getStartDateIcon().sendKeys(startdate);
	    pp.getEndDateIcon().sendKeys(enddate);
	  
	    pp.getSavebutton().click();

	    // ✅ VERIFY PROJECT
	    Assert.assertTrue(driver.getPageSource().contains(fname));
	    System.out.println("Project Created Successfully - VERIFIED");
	    
	    createContact cc=new createContact(driver);
	 cc.navigateTocontactuser();

	    	}



}