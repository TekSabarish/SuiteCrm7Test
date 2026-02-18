package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class CreateTarget {

    WebDriver driver;

    public CreateTarget(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[text()='Create Target']")
    private WebElement targetcreateButton;

    @FindBy(xpath = "//input[@name='last_name']")
    private WebElement targetlastName;

    @FindBy(xpath = "(//input[@title='Save'])[1]")
    private WebElement targetsaveButton;

    public WebElement getCreateButton() {
        return targetcreateButton;
    }

    public WebElement getLastName() {
        return targetlastName;
    }

    public WebElement getSaveButton() {
        return targetsaveButton;
    }
}
