import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Zadatak7ddan3 {
    public static void main(String[] args) {

        //NO CREDENTIALS

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        WebElement practiceLink = driver.findElement(By.cssSelector("a[href='https://practicetestautomation.com/practice/']"));
        practiceLink.click();


        WebElement testLoginPage = driver.findElement(By.cssSelector("a[href=\"https://practicetestautomation.com/practice-test-login/\"]"));
        testLoginPage.click();


        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//        wait.until(ExpectedConditions.urlToBe("https://practicetestautomation.com/logged-in-successfully/"));


        String expectedURL = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);

        WebElement errorMsg = driver.findElement(By.id("error"));

        String usernameError = "Your username is invalid!";
        Assert.assertEquals(errorMsg.getText(), usernameError);



        //id="error"  Your password is invalid! Your username is invalid!
    }

}
