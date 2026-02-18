package baseclass;

import java.sql.SQLException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

import com.comcast.crm.Objectrepositoryutility.Homepage;

import com.comcast.crm.generic.databaseutility.DataBaseUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.generic.webdriverutility.javaUtility;
import com.crm.ninzahrm.objectrepotry.loginpage;

import genericyutility.ExcelUtility;
import genericyutility.propertyfileutility;

public class baseclass {

    public WebDriver driver = null;
    public static WebDriver sdriver = null;

    public DataBaseUtility dlib = new DataBaseUtility();
    public propertyfileutility fis = new propertyfileutility();
    public javaUtility jlib = new javaUtility();
    public WebDriverUtility wlib = new WebDriverUtility();
    public ExcelUtility elib = new ExcelUtility();

    // ================= DATABASE CONNECTION =================

    @BeforeSuite(alwaysRun = true)
    public void configBS() {
        System.out.println("==== Connect DATABASE ====");
        dlib.getDBconnection();
    }

    // ================= LAUNCH BROWSER + LOGIN =================

    @BeforeMethod(alwaysRun = true)
    public void configBM() throws Throwable {

        System.out.println("==== Launch Browser ====");

        String BROWSER = fis.getDataFromPropertiesFile("browser");

        if (BROWSER.equalsIgnoreCase("chrome")) {

            //  Disable Password Popup + Notifications

            Map<String, Object> chromePrefs = new HashMap<>();
            chromePrefs.put("credentials_enable_service", false);
            chromePrefs.put("profile.password_manager_enabled", false);
            chromePrefs.put("profile.password_manager_leak_detection", false);
            chromePrefs.put("profile.default_content_setting_values.notifications", 2);

            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.setExperimentalOption("prefs", chromePrefs);
            chromeOptions.addArguments("--disable-notifications");

            driver = new ChromeDriver(chromeOptions);

        } else if (BROWSER.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (BROWSER.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        sdriver = driver;

        System.out.println("==== Login to Application ====");

        String URL = fis.getDataFromPropertiesFile("url");
        String USERNAME = fis.getDataFromPropertiesFile("username");
        String PASSWORD = fis.getDataFromPropertiesFile("password");

        driver.get(URL);

       Com.ComCast.Crm.ObjectRepoUtility.LoginPage lp=new Com.ComCast.Crm.ObjectRepoUtility.LoginPage(driver);
        lp.logintoapp(USERNAME, PASSWORD);
    }

    // ================= LOGOUT + CLOSE BROWSER =================

    @AfterMethod(alwaysRun = true)
    public void configAM() {

        System.out.println("==== Logout from Application ====");

        try {
            Homepage hp = new Homepage(driver);
            hp.signout();
        } catch (Exception e) {
            System.out.println("Logout skipped");
        }

        System.out.println("==== Close Browser ====");

        try {
            driver.quit();
        } catch (Exception e) {
            System.out.println("Driver already closed");
        }
    }

    // ================= CLOSE DATABASE =================

    @AfterSuite(alwaysRun = true)
    public void configAS() throws SQLException {
        System.out.println("==== Close DATABASE ====");
        dlib.closeDbconnection();
    }
}
