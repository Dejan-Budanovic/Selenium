import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Zadatak7edan3 {
    public static void main(String[] args) {

        //LOGOUT

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String validUsername = "student";
        String validPassword = "Password123";


        WebElement practiceLink = driver.findElement(By.cssSelector("a[href='https://practicetestautomation.com/practice/']"));
        practiceLink.click();



        WebElement testLoginPage = driver.findElement(By.cssSelector("a[href=\"https://practicetestautomation.com/practice-test-login/\"]"));
        testLoginPage.click();

        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.sendKeys(validUsername);
        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys(validPassword);
        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.urlToBe("https://practicetestautomation.com/logged-in-successfully/"));


        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        String expectedTitle = "Logged In Successfully | Practice Test Automation";
        Assert.assertEquals(driver.getTitle(), expectedTitle);

        WebElement logoutButton = driver.findElement(By.linkText("Log out"));

        Assert.assertTrue(logoutButton.isDisplayed());

        logoutButton.click();

        WebDriverWait wdwait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wdwait.until(ExpectedConditions.urlToBe("https://practicetestautomation.com/practice-test-login/"));

        String expectedURLafterLogout = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURLafterLogout);

        String expectedTitleafterLogout = "Test Login | Practice Test Automation";
        Assert.assertEquals(driver.getTitle(), expectedTitleafterLogout);

        WebElement submitButton1 = driver.findElement(By.id("submit"));

        Assert.assertTrue(submitButton1.isDisplayed());


        WebElement logoutBtn = driver.findElement(By.linkText("Log out"));
        //Assert.assertFalse(logoutBtn.isDisplayed());
        boolean isPresent =false;
        try {
            isPresent = driver.findElement(By.linkText("Log out")).isDisplayed();
        } catch (Exception e) {
            //System.out.println(e);
        }

        Assert.assertFalse(isPresent);


    }
}
