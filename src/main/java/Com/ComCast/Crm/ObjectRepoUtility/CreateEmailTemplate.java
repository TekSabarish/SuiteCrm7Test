package Com.ComCast.Crm.ObjectRepoUtility;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class CreateEmailTemplate {

    WebDriver driver;

    public CreateEmailTemplate(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//div[@class='actionmenulink'])[1]")
    		
    private WebElement createButton;

    @FindBy(xpath = "//input[@name='name']")
    private WebElement templateName;

    @FindBy(xpath = "//input[@title='Save']")
    private WebElement saveButton;
    
    @FindBy(xpath = "//input[@onclick='onClickTemplateSubject(this);']")
    private WebElement emailsubject;

    public WebElement getEmailsubject() {
		return emailsubject;
	}

	public WebElement getCreateButton() {
        return createButton;
    }

    public WebElement getTemplateName() {
        return templateName;
    }

    public WebElement getSaveButton() {
        return saveButton;
    }
}
