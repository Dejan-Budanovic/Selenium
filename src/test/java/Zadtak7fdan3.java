import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class Zadtak7fdan3 {
    public static void main(String[] args) {

        // VALID PASSWORD ALL UPPERCASE

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String validUsername = "STUDENT";
        String validUppercasePassword = "PASSWORD123";


        WebElement practiceLink = driver.findElement(By.cssSelector("a[href='https://practicetestautomation.com/practice/']"));
        practiceLink.click();



        WebElement testLoginPage = driver.findElement(By.cssSelector("a[href=\"https://practicetestautomation.com/practice-test-login/\"]"));
        testLoginPage.click();

        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.sendKeys(validUsername);
        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys(validUppercasePassword);
        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();


        String expectedURL = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        WebElement errorMsg = driver.findElement(By.id("error"));

        String usernameError = "Your password is invalid!";
        Assert.assertEquals(errorMsg.getText(), usernameError);
    }
}
