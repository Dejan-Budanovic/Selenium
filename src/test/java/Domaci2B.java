import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class Domaci2B {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        String invalidUsername = "invalidUsername";
        String invalidPassword = "invalidPassword";

        WebElement usernameInput = driver.findElement(By.id("user-name"));
        usernameInput.sendKeys(invalidUsername);

        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys(invalidPassword);

        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        //----------------
        String expectedURL = "https://www.saucedemo.com/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

       WebElement errorMessage = driver.findElement(By.cssSelector("h3[data-test='error']"));
        Assert.assertTrue(errorMessage.isDisplayed());

    }
}
