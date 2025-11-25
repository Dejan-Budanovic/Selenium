import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Domaci2A {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));


        String validUsername = "standard_user";
        String validPassword = "secret_sauce";

        WebElement usernameInput = driver.findElement(By.id("user-name"));
        usernameInput.sendKeys(validUsername);

        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys(validPassword);

        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        //----------------
        String expectedURL = "https://www.saucedemo.com/inventory.html";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        WebElement shoppingCartLink = driver.findElement(By.cssSelector("a[data-test='shopping-cart-link']"));
        Assert.assertTrue(shoppingCartLink.isDisplayed());



    }
}
