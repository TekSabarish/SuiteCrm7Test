package SuitecrmSmokeTestPac;

import org.testng.annotations.Test;

import org.testng.AssertJUnit;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Com.ComCast.Crm.ObjectRepoUtility.HomePage;

import Com.ComCast.Crm.ObjectRepoUtility.createContact;
import baseclass.baseclass;


public class SmokeTestCase extends baseclass {

	
	@Test 
	

	 	public void ViewConTactandEmployTest() throws Throwable {

		    HomePage hp = new HomePage(driver);
		    hp.navigateTocontactslink();

		    AssertJUnit.assertTrue(driver.findElement(
		            By.xpath("//h2[contains(text(),'CREATE')]")).isDisplayed());

		    AssertJUnit.assertTrue(driver.findElement(
		            By.xpath("//input[@value='Save']")).isDisplayed());

		    AssertJUnit.assertTrue(driver.findElement(
		            By.xpath("//input[@value='Cancel']")).isDisplayed());

		    AssertJUnit.assertTrue(driver.findElement(
		            By.xpath("//input[@name='last_name']")).isDisplayed());

		    System.out.println("===== Create Contact Page UI verified successfully =====");

		    // Navigate to Employees
		    hp.navigateToEmployesslink();

		    // WAIT UNTIL PAGE LOADS
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		    wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//h2[contains(text(),'Employees')]")));

		    AssertJUnit.assertTrue(driver.findElement(
		            By.xpath("//h2[contains(text(),'Employees')]")).isDisplayed());

		    System.out.println("===== Employees Page UI verified successfully =====");
		}

       
	
		
	 
		
       	 
       	 
       	 @Test 
       	 
       	public void ViewCalenderCallTest() throws Throwable { 
       		 
       		 
       		 
       		HomePage hp = new HomePage(driver);

       	// Navigate to Calendar
       	hp.navigateToCalendarlink();

       	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
       	wait.until(ExpectedConditions.visibilityOfElementLocated(
       	        By.xpath("//h2[contains(text(),'Calendar')]")));

       	AssertJUnit.assertTrue(driver.findElement(
       	        By.xpath("//h2[contains(text(),'Calendar')]")).isDisplayed());

       	System.out.println("===== Calendar Page UI verified successfully =====");

       	// Navigate to Calls directly
       	hp.navigateToCallslink();

       	wait.until(ExpectedConditions.visibilityOfElementLocated(
       	        By.xpath("//h2[contains(text(),'Calls')]")));

       	AssertJUnit.assertTrue(driver.findElement(
       	        By.xpath("//h2[contains(text(),'Calls')]")).isDisplayed());

       	System.out.println("===== Calls Page UI verified successfully =====");

    	    
    }
     
      	 @Test 
       	 
        	public void ViewOppourtunityTest() throws Throwable { 
      		 
      		 
      		 
      		 
      		
    	    System.out.println("====login  verified successfully====");
    	    
    	    
    	    
    	    
    	    
    	    
    	    HomePage hp = new HomePage(driver);
    	    hp.navigateToOpportunitylink();
    	    
    	    AssertJUnit.assertTrue(driver.findElement(By.xpath("//h2[@class='module-title-text']")).isDisplayed());
    	    
    	    
    	    System.out.println("====Opportunity Page UI verified successfully====");
    	    
    	    
    	    
    	    createContact cc=new createContact(driver);
    	    cc.navigateTocontactuser();
    	    driver.quit();
    	    
    	    
}
      	 
}
	

