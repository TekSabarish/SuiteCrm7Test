package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class TargetListPage {

    WebDriver driver;

    public TargetListPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()='Create']")
    private WebElement createButton;

    @FindBy(name = "name")
    private WebElement targetListName;

    @FindBy(xpath = "//input[@title='Save']")
    private WebElement saveButton;

    public WebElement getCreateButton() {
        return createButton;
    }

    public WebElement getTargetListName() {
        return targetListName;
    }

    public WebElement getSaveButton() {
        return saveButton;
    }

    public void linkTargetToTargetList(String targetName) {
        driver.findElement(By.xpath("//a[text()='Select']")).click();
        driver.findElement(By.xpath("//a[text()='" + targetName + "']")).click();
    }
}
