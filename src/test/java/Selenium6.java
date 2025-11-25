import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Selenium6 {
    public static void main(String[] args) throws InterruptedException {


        //Sleepers - ceka onoliko vremena koliko zadamo dok ne nastavi dalje sa radom
        //Implicit wait - ceka odredjeno vreme dok se ne pojavi element
        //Explicit wait - ceka dok se ne ispuni odredjen uslov

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com/");


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        String userEmail = "dejanbudanovic@yahoo.com";
        String userPassword = "6dZS.6)eL8@$j9q";
        String username = "dejanbudanovic";

        Thread.sleep(3000);
        WebElement logInBtn = driver.findElement(By.linkText("Log in"));
        logInBtn.click();
        Thread.sleep(3000);
        WebElement userNameTextArea = driver.findElement(By.id("usernameOrEmail"));
        userNameTextArea.sendKeys(userEmail);
        WebElement continueBtn = driver.findElement(By.cssSelector("button[type='submit']"));
        continueBtn.click();

        WebDriverWait wait  = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("password"))));
        //Thread.sleep(1000);
        WebElement passwordTextArea = driver.findElement(By.id("password"));
        passwordTextArea.sendKeys(userPassword);
        continueBtn.click();
        //Thread.sleep(7000);
       // wait.until(ExpectedConditions.urlToBe(""));

        WebElement userImg = driver.findElement( By.cssSelector("img[alt='dejanbudanovic']"));
        WebElement welcomeMsg = driver.findElement(By.className("masterbar__item-howdy-howdy"));
        Assert.assertTrue(userEmail.contains(userImg.getAttribute("alt")));
        Assert.assertTrue(welcomeMsg.getText().contains(username));


    }
}
