import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class Zadatak8dan4 {

    WebDriver driver;
    WebDriverWait wait;

    String validUsername = "student";
    String validPassword = "Password123";

    String invalidUsername = "username1";
    String invalidPassword = "Passwor123";

    @BeforeClass
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));



    }

    @BeforeMethod
    public void pageSetUp(){

        driver.navigate().to("https://practicetestautomation.com/");
        WebElement practiceButton = driver.findElement(By.id("menu-item-20"));
        practiceButton.click();

        WebElement practiceLink = driver.findElement(By.cssSelector("a[href='https://practicetestautomation.com/practice-test-login/']"));
        practiceLink.click();


    }

    @Test
    public void userCanLoginWithValidCredentials(){

        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.clear();
        usernameInput.sendKeys(validUsername);

        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.clear();
        passwordInput.sendKeys(validPassword);

        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        WebElement logoutButton = driver.findElement(By.linkText("Log out"));
        Assert.assertTrue(logoutButton.isDisplayed());

        String expectedUrl = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);


    }

    @Test
    public void userCannotLoginWithInvalidUsernameAndValidPassword(){

        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.clear();
        usernameInput.sendKeys(invalidUsername);

        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.clear();
        passwordInput.sendKeys(validPassword);

        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        String expectedURL = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        WebElement errorMsg = driver.findElement(By.id("error"));
        wait.until(ExpectedConditions.textToBePresentInElement(errorMsg, "Your username is invalid!"));


        String usernameError = "Your username is invalid!";
        Assert.assertEquals(errorMsg.getText(), usernameError);
    }

    @Test
    public void userCannotLoginWithValidUsernameAndInvalidPassword(){

        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.clear();
        usernameInput.sendKeys(validUsername);

        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.clear();
        passwordInput.sendKeys(invalidPassword);

        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        String expectedURL = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        WebElement errorMsg = driver.findElement(By.id("error"));

        wait.until(ExpectedConditions.textToBePresentInElement(errorMsg, "Your password is invalid!"));
        String usernameError = "Your password is invalid!";
        Assert.assertEquals(errorMsg.getText(), usernameError);
    }
    @Test
    public void userCannotLoginWithInvalidUsernameAndInvalidPassword(){

        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.clear();
        usernameInput.sendKeys(invalidUsername);

        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.clear();
        passwordInput.sendKeys(invalidPassword);

        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        String expectedURL = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        WebElement errorMsg = driver.findElement(By.id("error"));

        wait.until(ExpectedConditions.textToBePresentInElement(errorMsg, "Your username is invalid!"));


        String usernameError = "Your username is invalid!";
        Assert.assertEquals(errorMsg.getText(), usernameError);
    }

    @Test
    public void userCannotLoginWithNoCredentials(){
        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.clear();


        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.clear();


        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        String expectedURL = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        WebElement errorMsg = driver.findElement(By.id("error"));

        wait.until(ExpectedConditions.textToBePresentInElement(errorMsg, "Your username is invalid!"));


        String usernameError = "Your username is invalid!";
        Assert.assertEquals(errorMsg.getText(), usernameError);

    }

    @Test
    public  void userCanLogOut(){
        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.sendKeys(validUsername);
        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys(validPassword);
        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        wait.until(ExpectedConditions.urlToBe("https://practicetestautomation.com/logged-in-successfully/"));


        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        String expectedTitle = "Logged In Successfully | Practice Test Automation";
        Assert.assertEquals(driver.getTitle(), expectedTitle);

        WebElement logoutButton = driver.findElement(By.linkText("Log out"));

        Assert.assertTrue(logoutButton.isDisplayed());

        logoutButton.click();

//        WebDriverWait wdwait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.urlToBe("https://practicetestautomation.com/practice-test-login/"));

        String expectedURLafterLogout = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURLafterLogout);

        String expectedTitleafterLogout = "Test Login | Practice Test Automation";
        Assert.assertEquals(driver.getTitle(), expectedTitleafterLogout);

        WebElement submitButton1 = driver.findElement(By.id("submit"));

        Assert.assertTrue(submitButton1.isDisplayed());



        boolean isPresent =false;
        try {
            isPresent = driver.findElement(By.linkText("Log out")).isDisplayed();

        } catch (Exception e) {

        }

        Assert.assertFalse(isPresent);
    }

    @AfterMethod
    public void clearCookies(){
        driver.manage().deleteAllCookies();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();

    }





}
