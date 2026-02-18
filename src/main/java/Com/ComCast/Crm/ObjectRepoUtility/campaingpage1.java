package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class campaingpage1 {

    WebDriver driver;

    public campaingpage1() {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()='Create']")
    private WebElement createCampButton;

    @FindBy(name = "name")
    private WebElement campaignName;

    @FindBy(xpath = "//input[@title='Save']")
    private WebElement saveButton;

    public WebElement getCreateCampButton() {
        return createCampButton;
    }

    public WebElement getCampaignName() {
        return campaignName;
    }

    public WebElement getSaveButton() {
        return saveButton;
    }

    // Linking Email Marketing
    public void linkEmailMarketing(String emailTemplateName) {
        driver.findElement(By.xpath("//a[text()='Email Marketing']")).click();
        driver.findElement(By.xpath("//input[@value='Create']")).click();
        driver.findElement(By.name("name")).sendKeys(emailTemplateName);
        driver.findElement(By.xpath("//input[@title='Save']")).click();
    }
}
