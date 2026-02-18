package WebDriverUtility;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	public void waitForPageToLoad(WebDriver driver) {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		
	}
	public void waitforElementPresent(WebDriver driver , WebElement element ) {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
    
	public void switchToTabOnURL(WebDriver driver,String partailURL) {
		
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it = set.iterator();
		
		while(it.hasNext()) {
			
			String WindowID=it.next();
			driver.switchTo().window(WindowID);
			
			String acturl=driver.getCurrentUrl();
			if(acturl.contains(partailURL)) {
				break;
			}
		}
			
			
			
			
		}
		public void switchToTabOnTitle(WebDriver driver,String partailtitle) {
			
			Set<String> set = driver.getWindowHandles();
			Iterator<String> it = set.iterator();
			
			while(it.hasNext()) {
				
				String WindowID=it.next();
				driver.switchTo().window(WindowID);
				
				String acturl=driver.getTitle();
				if(acturl.contains(partailtitle)) {
					break;
				
				
				
				
			}
			
		
		
			}
			
			
			
	}
		
		//in INTERVIEW ASK WE CAN DO OVERLOAD METHOD YES U EXPLAIN THIS ONE  BECASUE THE METHOD 
		//NAME SAME BUT ARGUMENTS IS DIFFERENT.
	public void switchtoframe(WebDriver driver,int index) {
		driver.switchTo().frame(index);
		
	}
		public void switchtoframe(WebDriver driver,String nameID) {
			driver.switchTo().frame(nameID);
		
		
		
		
	}
		public void switchtoframe(WebDriver driver,WebElement  element) {
			driver.switchTo().frame(element);
		
		 
		
		
}
	public void switchtoAlertAndaccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
		public void switchtoAlertAndDismiss(WebDriver driver) {
			driver.switchTo().alert().dismiss();
	}
		
		public void select (WebElement element,String text) {
			
			Select sel=new Select(element);
			
			sel.selectByVisibleText(text);
			
			
		}
public void select (WebElement element,int index) {
			
			Select sel=new Select(element);
			
			sel.selectByIndex(index);
			
			
			
		}
public void mousemoveOnElement(WebDriver driver, WebElement element) {
	
	
	Actions act =new Actions(driver);
	act.moveToElement(element).perform();
	
	  }

  public void doubleclick(WebDriver driver, WebElement element) {
	  Actions act =new Actions(driver);
	  act.doubleClick(element).perform();
	  
  }
  public void maximizeWindow(WebDriver driver) {
	// TODO Auto-generated method stub
	
  }

		
}

